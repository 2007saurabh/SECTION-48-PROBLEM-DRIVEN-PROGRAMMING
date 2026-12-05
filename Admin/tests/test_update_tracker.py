import tempfile
import unittest
from datetime import date, datetime, timezone
from pathlib import Path
from unittest.mock import patch

from Admin.scripts import update_tracker


class TrackerTests(unittest.TestCase):
    def test_tracker_marks_submissions_late_after_midnight(self):
        earlier = datetime(2026, 12, 5, 18, 29, 59, tzinfo=timezone.utc)
        later = datetime(2026, 12, 5, 18, 30, tzinfo=timezone.utc)
        earlier_path = "Students/earlier-student/Assignment-01/main.java"
        later_path = "Students/later-student/Assignment-01/main.java"

        with tempfile.TemporaryDirectory() as directory:
            root = Path(directory)
            for path in (earlier_path, later_path):
                file_path = root / path
                file_path.parent.mkdir(parents=True, exist_ok=True)
                file_path.write_text("class Main {}", encoding="utf-8")

            def git_output(*args):
                if args[0] == "ls-files":
                    return (args[-1] + "main.java\0").encode()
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
                            "deadline": "2026-12-05",
                            "due_date": date(2026, 12, 5),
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

        self.assertNotIn("Similarity", report)
        self.assertNotIn("review", report)
        self.assertIn("| Student Name | GitHub Username |", report)
        self.assertIn(
            "| Earlier Student | earlier | Submitted<br>1/1 files<br>Completed: 2026-12-05 18:29:59+00:00 |",
            report,
        )
        self.assertIn(
            "| Later Student | later | Late<br>1/1 files<br>Completed: 2026-12-05 18:30:00+00:00 |",
            report,
        )


if __name__ == "__main__":
    unittest.main()
