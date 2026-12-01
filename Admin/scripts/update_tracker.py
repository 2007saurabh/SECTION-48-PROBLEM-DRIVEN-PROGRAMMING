#!/usr/bin/env python3
"""Generate the Markdown tracker from student files committed on the current branch."""

import csv
import html
import re
import subprocess
from datetime import date, datetime, timezone
from pathlib import Path

if __package__:
    from .similarity import find_reviews, is_source_file
else:
    from similarity import find_reviews, is_source_file

ROOT = Path(__file__).resolve().parents[2]
ADMIN = ROOT / "Admin"
STUDENT_FIELDS = ("student_name", "github_username", "folder")
ASSIGNMENT_FIELDS = ("assignment_id", "assignment_title", "deadline", "required_files")
SAFE_ID = re.compile(r"[A-Za-z0-9][A-Za-z0-9-]*\Z")
SAFE_FOLDER = re.compile(r"[a-z0-9]+(?:-[a-z0-9]+)*\Z")
FILE_HISTORY = {}


def read_csv(filename, fields):
    with (ROOT / filename).open(newline="", encoding="utf-8-sig") as source:
        reader = csv.DictReader(source)
        if reader.fieldnames != list(fields):
            raise ValueError(f"{filename} must have columns: {', '.join(fields)}.")
        rows = []
        for line_number, row in enumerate(reader, start=2):
            if None in row:
                raise ValueError(f"{filename}:{line_number}: too many CSV fields.")
            rows.append({key: (value or "").strip() for key, value in row.items()})
        return rows


def load_students():
    students = []
    usernames = set()
    folders = set()
    for line_number, row in enumerate(
        read_csv("Admin/config/students.csv", STUDENT_FIELDS), start=2
    ):
        name, username, folder = (row[field] for field in STUDENT_FIELDS)
        if not name and not username:
            if not SAFE_FOLDER.fullmatch(folder):
                raise ValueError(
                    f"Admin/config/students.csv:{line_number}: invalid folder {folder!r}."
                )
            if folder.casefold() in folders:
                raise ValueError(f"Admin/config/students.csv:{line_number}: duplicate folder {folder!r}.")
            folders.add(folder.casefold())
            continue
        elif not name or not SAFE_FOLDER.fullmatch(folder):
            raise ValueError(
                f"Admin/config/students.csv:{line_number}: student name and valid folder are required."
            )
        if folder.casefold() in folders:
            raise ValueError(f"Admin/config/students.csv:{line_number}: duplicate folder {folder!r}.")
        folders.add(folder.casefold())
        if username:
            if username.casefold() in usernames:
                raise ValueError(
                    f"Admin/config/students.csv:{line_number}: duplicate GitHub username {username!r}."
                )
            usernames.add(username.casefold())
        students.append(row)
    return students


def load_assignments():
    assignments = []
    identifiers = set()
    for line_number, row in enumerate(
        read_csv("Admin/config/assignments.csv", ASSIGNMENT_FIELDS), start=2
    ):
        assignment_id, title, deadline, required_files = (
            row[field] for field in ASSIGNMENT_FIELDS
        )
        if not assignment_id or not title or not SAFE_ID.fullmatch(assignment_id):
            raise ValueError(
                f"Admin/config/assignments.csv:{line_number}: provide a title and safe assignment ID."
            )
        try:
            required_files = int(required_files)
            if required_files < 1:
                raise ValueError
        except ValueError as error:
            raise ValueError(
                f"Admin/config/assignments.csv:{line_number}: required_files must be a positive integer."
            ) from error
        if assignment_id.casefold() in identifiers:
            raise ValueError(
                f"Admin/config/assignments.csv:{line_number}: duplicate assignment ID {assignment_id!r}."
            )
        identifiers.add(assignment_id.casefold())
        due_date = None
        if deadline:
            try:
                due_date = date.fromisoformat(deadline)
                if due_date.isoformat() != deadline:
                    raise ValueError
            except ValueError as error:
                raise ValueError(
                    f"Admin/config/assignments.csv:{line_number}: deadline must use YYYY-MM-DD."
                ) from error
        assignments.append(
            {**row, "due_date": due_date, "required_files": required_files}
        )
    return assignments


def git_output(*args):
    return subprocess.run(
        ["git", *args], cwd=ROOT, check=True, capture_output=True
    ).stdout


def file_history(path):
    if path in FILE_HISTORY:
        return FILE_HISTORY[path]
    output = git_output(
        "log",
        "--first-parent",
        "--diff-filter=A",
        "--format=%H%x00%cI",
        "--reverse",
        "--",
        path,
    ).decode("ascii").splitlines()
    if not output or "\0" not in output[0]:
        raise ValueError(
            f"Cannot determine when the assignment file was first added: {path}."
        )
    commit, timestamp = output[0].split("\0", 1)
    FILE_HISTORY[path] = (datetime.fromisoformat(timestamp), commit)
    return FILE_HISTORY[path]


def markdown_cell(value):
    return html.escape(value.replace("\r", " ").replace("\n", " "), quote=False).replace("|", "&#124;")


def generate():
    students = load_students()
    assignments = load_assignments()
    if not assignments:
        raise ValueError("Admin/config/assignments.csv does not contain any assignments.")

    statuses = []
    submitted_count = 0
    in_progress_count = 0
    pending_count = 0
    file_records = []
    student_names = {student["folder"]: student["student_name"] for student in students}
    for student in students:
        student_statuses = []
        for assignment in assignments:
            folder = student["folder"]
            assignment_id = assignment["assignment_id"]
            prefix = f"Students/{folder}/{assignment_id}/"
            tracked = git_output("ls-files", "-z", "--", prefix)
            files = [
                path
                for path in tracked.decode("utf-8", errors="surrogateescape").split("\0")
                if path
                and not Path(path).name == ".gitkeep"
                and (ROOT / path).is_file()
                and not (ROOT / path).is_symlink()
                and (ROOT / path).stat().st_size > 0
            ]
            file_count = len(files)
            required_files = assignment["required_files"]
            if not file_count:
                pending_count += 1
                student_statuses.append(("Pending", 0, required_files, None, None))
                continue
            file_timestamps = []
            for path in files:
                submitted_at, _ = file_history(path)
                file_timestamps.append(submitted_at)
                if is_source_file(path):
                    content = (ROOT / path).read_text(
                        encoding="utf-8", errors="replace"
                    )
                    file_records.append(
                        {
                            "assignment_id": assignment_id,
                            "content": content,
                            "folder": folder,
                            "path": path,
                            "submitted_at": submitted_at,
                        }
                    )
            first_file_at = min(file_timestamps)
            if file_count < required_files:
                in_progress_count += 1
                status = "In progress"
                completed_at = None
            else:
                submitted_count += 1
                completed_at = sorted(file_timestamps)[required_files - 1]
                late = (
                    bool(assignment["due_date"])
                    and completed_at.astimezone(timezone.utc).date()
                    > assignment["due_date"]
                )
                status = "Late" if late else "Submitted"
            student_statuses.append(
                (status, file_count, required_files, first_file_at, completed_at)
            )
        statuses.append(student_statuses)

    similarity_reviews = find_reviews(file_records)
    total_assignments = len(students) * len(assignments)
    percentage = submitted_count * 100 / total_assignments if total_assignments else 0
    lines = [
        "# Submission Tracker",
        "",
        "Generated automatically from tracked assignment files on `main`. A submission is counted only after its files are merged into this branch.",
        "",
        f"- **Total students:** {len(students)}",
        f"- **Total assignments:** {len(assignments)}",
        f"- **Total submitted assignments:** {submitted_count}",
        f"- **Total in-progress assignments:** {in_progress_count}",
        f"- **Total pending assignments:** {pending_count}",
        f"- **Overall submission percentage:** {percentage:.1f}%",
        "",
    ]
    headers = ["Student Name", "GitHub Username"]
    for assignment in assignments:
        title = markdown_cell(assignment["assignment_title"])
        assignment_id = markdown_cell(assignment["assignment_id"])
        deadline = assignment["deadline"]
        due = f"<br>Due: {markdown_cell(deadline)}" if deadline else ""
        required = assignment["required_files"]
        headers.append(f"{assignment_id}<br>{title}<br>Required files: {required}{due}")
    lines.extend(["| " + " | ".join(headers) + " |", "| " + " | ".join("---" for _ in headers) + " |"])
    for student, student_statuses in zip(students, statuses):
        name = markdown_cell(student["student_name"]) or "—"
        username = markdown_cell(student["github_username"]) or "—"
        cells = [name, username]
        for (
            status,
            file_count,
            required_files,
            first_file_at,
            completed_at,
        ) in student_statuses:
            cell = f"{status}<br>{file_count}/{required_files} files"
            if completed_at:
                cell += f"<br>Completed: {completed_at.isoformat(sep=' ', timespec='seconds')}"
            elif first_file_at:
                cell += f"<br>First file: {first_file_at.isoformat(sep=' ', timespec='seconds')}"
            cells.append(cell)
        lines.append("| " + " | ".join(cells) + " |")
    if similarity_reviews:
        lines.extend(
            [
                "",
                "## Similarity review (manual review only)",
                "",
                "| Student | Assignment | File | Similarity | Earlier student | Earlier file | Student submitted | Earlier submission |",
                "| --- | --- | --- | ---: | --- | --- | --- | --- |",
            ]
        )
        for (folder, assignment_id), reviews in sorted(similarity_reviews.items()):
            for review in sorted(reviews, key=lambda item: item["path"]):
                source = review["source"]
                lines.append(
                    "| "
                    + " | ".join(
                        [
                            markdown_cell(student_names[folder]),
                            markdown_cell(assignment_id),
                            markdown_cell(Path(review["path"]).name),
                            f"{review['score']:.1%}",
                            markdown_cell(student_names[source["folder"]]),
                            markdown_cell(Path(source["path"]).name),
                            review["submitted_at"].isoformat(
                                sep=" ", timespec="seconds"
                            ),
                            source["submitted_at"].isoformat(
                                sep=" ", timespec="seconds"
                            ),
                        ]
                    )
                    + " |"
                )
    lines.extend(
        [
            "",
            "File counts include non-empty regular files currently on `main`; `.gitkeep` files are excluded. The exact timestamp is the first-parent `main` commit committer time, including its timezone offset. Complete assignments show when the required file count was reached; partial assignments show their first-file time. **Late** means the required file count was reached after the configured deadline. Late submissions count as submitted. Similarity reviews compare the latest source files on `main`, within the same assignment and filename; submission times remain the first-add timestamps. The score weights formatting-preserving whole-file text similarity at 60% and comment-insensitive code-token similarity (including identifiers) at 40%; files need at least 20 tokens and scores of 94% or higher are listed with both submission times. Akshat Bhardwaj and Pragati Rungta are excluded from both sides of comparisons. These are review leads, not findings of misconduct.",
            "",
        ]
    )
    return "\n".join(lines)


if __name__ == "__main__":
    output = ADMIN / "SUBMISSION_TRACKER.md"
    output.write_text(generate(), encoding="utf-8")
    print(f"Updated {output.relative_to(ROOT)}")
