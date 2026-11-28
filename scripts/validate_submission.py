#!/usr/bin/env python3
"""Validate pull-request paths and student registration without executing submissions."""

import argparse
import csv
import re
import subprocess
import sys
from pathlib import PurePosixPath

ROOT = PurePosixPath("Students")
STUDENT_FIELDS = ("student_name", "github_username", "folder")
ASSIGNMENT_FIELDS = ("assignment_id", "assignment_title", "deadline")
SAFE_ID = re.compile(r"[A-Za-z0-9][A-Za-z0-9-]*\Z")
SAFE_FOLDER = re.compile(r"[a-z0-9]+(?:-[a-z0-9]+)*\Z")
SAFE_USERNAME = re.compile(r"[A-Za-z0-9](?:[A-Za-z0-9-]{0,37}[A-Za-z0-9])?\Z")


class ValidationError(Exception):
    """A submission or repository configuration is invalid."""


def read_csv(path, expected_fields):
    try:
        with path.open(newline="", encoding="utf-8-sig") as source:
            reader = csv.DictReader(source)
            if reader.fieldnames != list(expected_fields):
                raise ValidationError(
                    f"{path}: expected CSV columns {', '.join(expected_fields)}."
                )
            rows = []
            for line_number, row in enumerate(reader, start=2):
                if None in row:
                    raise ValidationError(f"{path}:{line_number}: too many CSV fields.")
                rows.append({key: (value or "").strip() for key, value in row.items()})
            return rows
    except OSError as error:
        raise ValidationError(f"Cannot read {path}: {error}") from error
    except csv.Error as error:
        raise ValidationError(f"Invalid CSV in {path}: {error}") from error


def load_students():
    students = {}
    folders = set()
    for line_number, row in enumerate(
        read_csv(__file_path("config/students.csv"), STUDENT_FIELDS), start=2
    ):
        name, username, folder = (row[field] for field in STUDENT_FIELDS)
        if not name and not username:
            if not SAFE_FOLDER.fullmatch(folder):
                raise ValidationError(
                    f"config/students.csv:{line_number}: invalid folder {folder!r}."
                )
            if folder.casefold() in folders:
                raise ValidationError(
                    f"config/students.csv:{line_number}: duplicate folder {folder!r}."
                )
            folders.add(folder.casefold())
            continue
        if not name or not username or not folder:
            raise ValidationError(
                f"config/students.csv:{line_number}: fill in the name, username, and folder together."
            )
        if not SAFE_USERNAME.fullmatch(username):
            raise ValidationError(
                f"config/students.csv:{line_number}: invalid GitHub username {username!r}."
            )
        if not SAFE_FOLDER.fullmatch(folder):
            raise ValidationError(
                f"config/students.csv:{line_number}: invalid folder {folder!r}."
            )
        key = username.casefold()
        if key in students:
            raise ValidationError(
                f"config/students.csv:{line_number}: duplicate GitHub username {username!r}."
            )
        if folder.casefold() in folders:
            raise ValidationError(
                f"config/students.csv:{line_number}: duplicate folder {folder!r}."
            )
        students[key] = folder
        folders.add(folder.casefold())
    return students


def load_assignments():
    assignments = set()
    for line_number, row in enumerate(
        read_csv(__file_path("config/assignments.csv"), ASSIGNMENT_FIELDS), start=2
    ):
        assignment_id, title, deadline = (row[field] for field in ASSIGNMENT_FIELDS)
        if not assignment_id or not title or not SAFE_ID.fullmatch(assignment_id):
            raise ValidationError(
                f"config/assignments.csv:{line_number}: provide a title and a safe assignment ID."
            )
        key = assignment_id.casefold()
        if key in assignments:
            raise ValidationError(
                f"config/assignments.csv:{line_number}: duplicate assignment ID {assignment_id!r}."
            )
        assignments.add(key)
        if deadline:
            try:
                from datetime import date

                if date.fromisoformat(deadline).isoformat() != deadline:
                    raise ValueError
            except ValueError as error:
                raise ValidationError(
                    f"config/assignments.csv:{line_number}: deadline must use YYYY-MM-DD."
                ) from error
    return assignments


def __file_path(relative_path):
    from pathlib import Path

    return Path(__file__).resolve().parents[1] / relative_path


def changed_paths(base, head):
    try:
        result = subprocess.run(
            ["git", "diff", "--no-renames", "--name-status", "-z", f"{base}...{head}"],
            check=True,
            capture_output=True,
        )
    except subprocess.CalledProcessError as error:
        detail = error.stderr.decode("utf-8", errors="replace").strip()
        raise ValidationError(f"Could not inspect pull-request changes: {detail}") from error
    fields = result.stdout.decode("utf-8", errors="surrogateescape").split("\0")
    if fields and fields[-1] == "":
        fields.pop()
    changes = []
    while fields:
        if len(fields) < 2:
            raise ValidationError("Could not parse the pull-request file changes.")
        changes.append((fields.pop(0), fields.pop(0)))
    return changes


def validate_path(path, registered_folder, assignments):
    if "\\" in path or "\x00" in path:
        raise ValidationError(f"Invalid submission path: {path!r}.")
    parts = PurePosixPath(path).parts
    if (
        len(parts) < 4
        or parts[0] != ROOT.name
        or parts[1] != registered_folder
        or any(part in ("", ".", "..") for part in parts)
        or not parts[2]
    ):
        raise ValidationError(
            f"{path}: submit files only under Students/{registered_folder}/<assignment-id>/."
        )
    if parts[2].casefold() not in assignments:
        raise ValidationError(
            f"{path}: {parts[2]!r} is not an assignment ID in config/assignments.csv."
        )


def validate(base, head, author):
    if not author:
        raise ValidationError("The pull request author could not be identified.")
    students = load_students()
    folder = students.get(author.casefold())
    if folder is None:
        raise ValidationError(
            f"GitHub user @{author} is not registered in config/students.csv."
        )
    assignments = load_assignments()
    if not assignments:
        raise ValidationError("config/assignments.csv does not contain any assignments.")
    changes = changed_paths(base, head)
    if not changes:
        raise ValidationError("No assignment files were changed in this pull request.")
    valid_file_count = 0
    for status, path in changes:
        if status not in ("A", "M"):
            raise ValidationError(
                f"{path}: only added or modified files are allowed; deletions and renames are not accepted."
            )
        validate_path(path, folder, assignments)
        valid_file_count += 1
    if not valid_file_count:
        raise ValidationError("No assignment files were submitted.")


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--base", required=True, help="Base commit SHA of the pull request")
    parser.add_argument("--head", required=True, help="Fetched pull request head commit SHA")
    parser.add_argument("--author", required=True, help="GitHub login of the pull request author")
    args = parser.parse_args()
    try:
        validate(args.base, args.head, args.author)
    except ValidationError as error:
        print(f"Submission validation failed: {error}", file=sys.stderr)
        return 1
    print("Submission validation passed: registered student and assignment paths are valid.")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
