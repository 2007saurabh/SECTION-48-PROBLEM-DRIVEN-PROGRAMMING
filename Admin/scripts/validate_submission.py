#!/usr/bin/env python3
"""Validate pull-request paths and student registration without executing submissions."""

import argparse
import csv
import re
import subprocess
import sys
from datetime import date
from pathlib import Path, PurePosixPath

ROOT = PurePosixPath("Students")
ADMIN = Path(__file__).resolve().parents[1]
STUDENT_FIELDS = ("student_name", "github_username", "folder")
ASSIGNMENT_FIELDS = ("assignment_id", "assignment_title", "deadline", "required_files")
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
        read_csv(ADMIN / "config/students.csv", STUDENT_FIELDS),
        start=2,
    ):
        name, username, folder = (row[field] for field in STUDENT_FIELDS)
        if not name and not username:
            if not SAFE_FOLDER.fullmatch(folder):
                raise ValidationError(
                    f"Admin/config/students.csv:{line_number}: invalid folder {folder!r}."
                )
            if folder.casefold() in folders:
                raise ValidationError(
                    f"Admin/config/students.csv:{line_number}: duplicate folder {folder!r}."
                )
            folders.add(folder.casefold())
            continue
        if not name or not folder:
            raise ValidationError(
                f"Admin/config/students.csv:{line_number}: fill in the name and folder."
            )
        if not SAFE_FOLDER.fullmatch(folder):
            raise ValidationError(
                f"Admin/config/students.csv:{line_number}: invalid folder {folder!r}."
            )
        key = username.casefold()
        if key in students:
            raise ValidationError(
                f"Admin/config/students.csv:{line_number}: duplicate GitHub username {username!r}."
            )
        if folder.casefold() in folders:
            raise ValidationError(
                f"Admin/config/students.csv:{line_number}: duplicate folder {folder!r}."
            )
        if not username:
            folders.add(folder.casefold())
            continue
        if not SAFE_USERNAME.fullmatch(username):
            raise ValidationError(
                f"Admin/config/students.csv:{line_number}: invalid GitHub username {username!r}."
            )
        students[key] = folder
        folders.add(folder.casefold())
    return students


def load_assignments():
    assignments = {}
    for line_number, row in enumerate(
        read_csv(ADMIN / "config/assignments.csv", ASSIGNMENT_FIELDS),
        start=2,
    ):
        assignment_id, title, deadline, required_files = (
            row[field] for field in ASSIGNMENT_FIELDS
        )
        if not assignment_id or not title or not SAFE_ID.fullmatch(assignment_id):
            raise ValidationError(
                f"Admin/config/assignments.csv:{line_number}: provide a title and a safe assignment ID."
            )
        try:
            required_files = int(required_files)
            if required_files < 1:
                raise ValueError
        except ValueError as error:
            raise ValidationError(
                f"Admin/config/assignments.csv:{line_number}: required_files must be a positive integer."
            ) from error
        key = assignment_id.casefold()
        if key in assignments:
            raise ValidationError(
                f"Admin/config/assignments.csv:{line_number}: duplicate assignment ID {assignment_id!r}."
            )
        assignments[key] = assignment_id
        if deadline:
            try:
                if date.fromisoformat(deadline).isoformat() != deadline:
                    raise ValueError
            except ValueError as error:
                raise ValidationError(
                    f"Admin/config/assignments.csv:{line_number}: deadline must use YYYY-MM-DD."
                ) from error
    return assignments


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
    assignment_id = assignments.get(parts[2].casefold())
    if assignment_id is None:
        raise ValidationError(
            f"{path}: {parts[2]!r} is not an assignment ID in Admin/config/assignments.csv."
        )
    if parts[2] != assignment_id:
        raise ValidationError(
            f"{path}: use the exact assignment ID {assignment_id!r} from Admin/config/assignments.csv."
        )
    if parts[-1] == ".gitkeep":
        raise ValidationError(f"{path}: folder markers are not assignment files.")


def validate_file(head, path):
    try:
        result = subprocess.run(
            ["git", "ls-tree", "-z", head, "--", path],
            check=True,
            capture_output=True,
        )
    except subprocess.CalledProcessError as error:
        detail = error.stderr.decode("utf-8", errors="replace").strip()
        raise ValidationError(f"Could not inspect submitted file {path}: {detail}") from error
    entries = [entry for entry in result.stdout.split(b"\0") if entry]
    if len(entries) != 1 or b"\t" not in entries[0]:
        raise ValidationError(f"{path}: the submission must contain a regular file.")
    metadata, returned_path = entries[0].split(b"\t", 1)
    mode, kind, object_id = metadata.decode("ascii").split()
    if returned_path.decode("utf-8", errors="surrogateescape") != path or kind != "blob" or mode not in ("100644", "100755"):
        raise ValidationError(f"{path}: only regular files are accepted.")
    size = subprocess.run(
        ["git", "cat-file", "-s", object_id],
        check=True,
        capture_output=True,
        text=True,
    ).stdout.strip()
    if size == "0":
        raise ValidationError(f"{path}: empty files are not valid assignment submissions.")


def validate(base, head, author, repository_owner):
    if not author:
        raise ValidationError("The pull request author could not be identified.")
    if repository_owner and author.casefold() == repository_owner.casefold():
        print("Submission validation skipped: repository-owner pull requests are maintenance changes.")
        return
    students = load_students()
    folder = students.get(author.casefold())
    if folder is None:
        raise ValidationError(
            f"GitHub user @{author} is not registered in Admin/config/students.csv."
        )
    assignments = load_assignments()
    if not assignments:
        raise ValidationError("Admin/config/assignments.csv does not contain any assignments.")
    changes = changed_paths(base, head)
    if not changes:
        raise ValidationError("No assignment files were changed in this pull request.")
    for status, path in changes:
        if status not in ("A", "M"):
            raise ValidationError(
                f"{path}: only added or modified files are allowed; deletions and renames are not accepted."
            )
        validate_path(path, folder, assignments)
        validate_file(head, path)


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--base", required=True, help="Base commit SHA of the pull request")
    parser.add_argument("--head", required=True, help="Fetched pull request head commit SHA")
    parser.add_argument("--author", required=True, help="GitHub login of the pull request author")
    parser.add_argument("--repository-owner", help="GitHub login of the repository owner")
    args = parser.parse_args()
    try:
        validate(args.base, args.head, args.author, args.repository_owner)
    except ValidationError as error:
        print(f"Submission validation failed: {error}", file=sys.stderr)
        return 1
    print("Submission validation passed: registered student and assignment paths are valid.")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
