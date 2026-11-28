#!/usr/bin/env python3
"""Generate the Markdown tracker from student files committed on the current branch."""

import csv
import html
import re
import subprocess
from datetime import date
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
ADMIN = ROOT / "Admin"
STUDENT_FIELDS = ("student_name", "github_username", "folder")
ASSIGNMENT_FIELDS = ("assignment_id", "assignment_title", "deadline")
SAFE_ID = re.compile(r"[A-Za-z0-9][A-Za-z0-9-]*\Z")
SAFE_FOLDER = re.compile(r"[a-z0-9]+(?:-[a-z0-9]+)*\Z")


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
        elif not name or not username or not SAFE_FOLDER.fullmatch(folder):
            raise ValueError(
                f"Admin/config/students.csv:{line_number}: complete student name, username, and folder are required."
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
        assignment_id, title, deadline = (row[field] for field in ASSIGNMENT_FIELDS)
        if not assignment_id or not title or not SAFE_ID.fullmatch(assignment_id):
            raise ValueError(
                f"Admin/config/assignments.csv:{line_number}: provide a title and safe assignment ID."
            )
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
        assignments.append({**row, "due_date": due_date})
    return assignments


def git_output(*args):
    return subprocess.run(
        ["git", *args], cwd=ROOT, check=True, capture_output=True
    ).stdout


def submitted_date(folder, assignment_id, files):
    dates = []
    for path in files:
        output = git_output(
            "log",
            "--first-parent",
            "--diff-filter=A",
            "--format=%cs",
            "--reverse",
            "--",
            path,
        ).decode("ascii").splitlines()
        if output:
            dates.append(output[0])
    if not dates:
        path = f"Students/{folder}/{assignment_id}"
        output = git_output("log", "--first-parent", "-1", "--format=%cs", "--", path)
        if output.strip():
            return output.decode("ascii").strip()
        raise ValueError(
            f"Cannot determine the main-branch submission date for {folder}/{assignment_id}."
        )
    return min(dates)


def markdown_cell(value):
    return html.escape(value.replace("\r", " ").replace("\n", " "), quote=False).replace("|", "&#124;")


def generate():
    students = load_students()
    assignments = load_assignments()
    if not assignments:
        raise ValueError("Admin/config/assignments.csv does not contain any assignments.")

    statuses = []
    submitted_count = 0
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
            if not files:
                student_statuses.append(("Pending", None))
                continue
            submitted_count += 1
            submitted = submitted_date(folder, assignment_id, files)
            late = bool(assignment["due_date"]) and date.fromisoformat(submitted) > assignment["due_date"]
            student_statuses.append(("Late" if late else "Submitted", submitted))
        statuses.append(student_statuses)

    total_assignments = len(students) * len(assignments)
    pending_count = total_assignments - submitted_count
    percentage = submitted_count * 100 / total_assignments if total_assignments else 0
    lines = [
        "# Submission Tracker",
        "",
        "Generated automatically from tracked assignment files on `main`. A submission is counted only after its files are merged into this branch.",
        "",
        f"- **Total students:** {len(students)}",
        f"- **Total assignments:** {len(assignments)}",
        f"- **Total submitted assignments:** {submitted_count}",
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
        headers.append(f"{assignment_id}<br>{title}{due}")
    lines.extend(["| " + " | ".join(headers) + " |", "| " + " | ".join("---" for _ in headers) + " |"])
    for student, student_statuses in zip(students, statuses):
        name = markdown_cell(student["student_name"]) or "—"
        username = markdown_cell(student["github_username"]) or "—"
        cells = [name, username]
        for status, submitted in student_statuses:
            cells.append(f"{status}<br>{submitted}" if submitted else status)
        lines.append("| " + " | ".join(cells) + " |")
    lines.extend(
        [
            "",
            "Submission dates are the first-parent `main` commit dates when assignment files were added. **Late** means that date is after the configured deadline; late work is included in submitted totals.",
            "",
        ]
    )
    return "\n".join(lines)


if __name__ == "__main__":
    output = ADMIN / "SUBMISSION_TRACKER.md"
    output.write_text(generate(), encoding="utf-8")
    print(f"Updated {output.relative_to(ROOT)}")
