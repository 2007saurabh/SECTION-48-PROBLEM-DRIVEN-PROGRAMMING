import tempfile
import unittest
from datetime import datetime, timezone
from pathlib import Path
from unittest.mock import patch

from Admin.scripts import update_tracker


class TrackerTests(unittest.TestCase):
    def test_similarity_uses_current_source_contents_after_a_file_is_edited(self):
        earlier = datetime(2026, 1, 1, tzinfo=timezone.utc)
        later = datetime(2026, 1, 2, tzinfo=timezone.utc)
        current_code = "\n".join(
            f"int item{index} = source{index} + offset{index};"
            for index in range(25)
        )
        earlier_path = "Students/earlier-student/Assignment-01/main.java"
        later_path = "Students/later-student/Assignment-01/main.java"
        old_later_code = "\n".join(
            f"long result{index} = input{index} * scale{index};"
            for index in range(25)
        )

        with tempfile.TemporaryDirectory() as directory:
            root = Path(directory)
            for path in (earlier_path, later_path):
                file_path = root / path
                file_path.parent.mkdir(parents=True, exist_ok=True)
                file_path.write_text(current_code, encoding="utf-8")

            def git_output(*args):
                if args[0] == "ls-files":
                    return (args[-1] + "main.java\0").encode()
                if args[0] == "show":
                    return (
                        current_code if args[1].endswith(earlier_path) else old_later_code
                    ).encode()
                self.fail(f"Unexpected git command: {args}")

            with (
                patch.object(update_tracker, "ROOT", root),
                patch.object(
                    update_tracker,
                    "load_students",
                    return_value=[
                        {
                            "student_name": "Earlier Student",
                            "github_username": "earlier",
                            "folder": "earlier-student",
                        },
                        {
                            "student_name": "Later Student",
                            "github_username": "later",
                            "folder": "later-student",
                        },
                    ],
                ),
                patch.object(
                    update_tracker,
                    "load_assignments",
                    return_value=[
                        {
                            "assignment_id": "Assignment-01",
                            "assignment_title": "Test assignment",
                            "deadline": "",
                            "due_date": None,
                            "required_files": 1,
                        }
                    ],
                ),
                patch.object(update_tracker, "git_output", side_effect=git_output),
                patch.object(
                    update_tracker,
                    "file_history",
                    side_effect=lambda path: (
                        (earlier if path == earlier_path else later),
                        "commit",
                    ),
                ),
            ):
                report = update_tracker.generate()

        self.assertIn("| Later Student | Assignment-01 | main.java | 100.0% |", report)
        self.assertIn("latest source files on `main`", report)
        self.assertIn("94% or higher", report)


if __name__ == "__main__":
    unittest.main()
