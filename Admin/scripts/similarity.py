"""Find substantial source-code overlap with earlier assignment submissions."""

import difflib
import re
from collections import defaultdict
from pathlib import PurePosixPath

THRESHOLD = 0.94
MIN_TOKENS = 20
FORMATTING_WEIGHT = 0.60
CODE_WEIGHT = 1 - FORMATTING_WEIGHT
EXCLUDED_STUDENTS = {"akshat-bhardwaj", "pragati-rungta"}
SOURCE_EXTENSIONS = {
    ".c",
    ".cc",
    ".cpp",
    ".cs",
    ".go",
    ".h",
    ".hpp",
    ".java",
    ".js",
    ".jsx",
    ".kt",
    ".kts",
    ".php",
    ".py",
    ".rb",
    ".rs",
    ".scala",
    ".sh",
    ".sql",
    ".swift",
    ".ts",
    ".tsx",
}
TOKEN_RE = re.compile(
    r"(?P<block_comment>/\*.*?\*/)"
    r"|(?P<line_comment>//[^\r\n]*|\#[^\r\n]*)"
    r"""|(?P<string>"(?:\\.|[^"\\])*"|'(?:\\.|[^'\\])*')"""
    r"|(?P<identifier>[A-Za-z_]\w*)"
    r"|(?P<number>\d+(?:\.\d+)?)"
    r"|(?P<operator>==|!=|<=|>=|->|=>|&&|\|\||\+\+|--|\+=|-=|\*=|/=|[^\s])",
    re.DOTALL,
)


def is_source_file(path):
    return PurePosixPath(path).suffix.lower() in SOURCE_EXTENSIONS


def tokenize(source):
    return [
        match.group()
        for match in TOKEN_RE.finditer(source)
        if match.lastgroup not in ("block_comment", "line_comment")
    ]


def similarity(left, right):
    left_tokens = tokenize(left)
    right_tokens = tokenize(right)
    if min(len(left_tokens), len(right_tokens)) < MIN_TOKENS:
        return 0.0
    formatting_similarity = difflib.SequenceMatcher(
        None, left, right, autojunk=False
    ).ratio()
    code_similarity = difflib.SequenceMatcher(
        None, left_tokens, right_tokens, autojunk=False
    ).ratio()
    return (
        FORMATTING_WEIGHT * formatting_similarity
        + CODE_WEIGHT * code_similarity
    )


def find_reviews(submissions):
    """Return each later student's strongest qualifying earlier match per assignment."""
    by_assignment = defaultdict(list)
    for submission in submissions:
        if (
            is_source_file(submission["path"])
            and submission["folder"].casefold() not in EXCLUDED_STUDENTS
        ):
            by_assignment[submission["assignment_id"]].append(submission)

    reviews = defaultdict(list)
    for submissions_in_assignment in by_assignment.values():
        for candidate in submissions_in_assignment:
            matches = []
            for source in submissions_in_assignment:
                if (
                    source["folder"] == candidate["folder"]
                    or PurePosixPath(source["path"]).name
                    != PurePosixPath(candidate["path"]).name
                    or source["submitted_at"] >= candidate["submitted_at"]
                ):
                    continue
                score = similarity(candidate["content"], source["content"])
                if score >= THRESHOLD:
                    matches.append((score, source["submitted_at"], source))
            if matches:
                score, _, source = max(
                    matches,
                    key=lambda match: (match[0], -match[1].timestamp(), match[2]["path"]),
                )
                reviews[(candidate["folder"], candidate["assignment_id"])].append(
                    {
                        "path": candidate["path"],
                        "score": score,
                        "submitted_at": candidate["submitted_at"],
                        "source": source,
                    }
                )
    return reviews
