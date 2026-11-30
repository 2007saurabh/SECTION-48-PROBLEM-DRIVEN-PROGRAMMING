import unittest
from datetime import datetime, timezone

from Admin.scripts.similarity import find_reviews, similarity, tokenize


class SimilarityTests(unittest.TestCase):
    def test_tokenizer_ignores_whitespace_and_comments(self):
        first = "int main() { /* setup */ return 42; }"
        second = "int  main(){\n// setup\nreturn 42;}"

        self.assertEqual(tokenize(first), tokenize(second))

    def test_similarity_requires_at_least_twenty_tokens_and_exceeds_threshold(self):
        code = " ".join(f"token{index}" for index in range(25))

        self.assertGreater(similarity(code, code), 0.75)
        self.assertEqual(similarity("int x;", "int x;"), 0.0)

    def test_only_later_submission_is_flagged_against_earlier_student(self):
        earlier = datetime(2026, 1, 1, tzinfo=timezone.utc)
        later = datetime(2026, 1, 2, tzinfo=timezone.utc)
        code = " ".join(f"token{index}" for index in range(25))
        submissions = [
            {
                "assignment_id": "Assignment-01",
                "content": code,
                "folder": "first-student",
                "path": "Students/first-student/Assignment-01/main.java",
                "submitted_at": earlier,
            },
            {
                "assignment_id": "Assignment-01",
                "content": code,
                "folder": "later-student",
                "path": "Students/later-student/Assignment-01/main.java",
                "submitted_at": later,
            },
        ]

        reviews = find_reviews(submissions)

        self.assertNotIn(("first-student", "Assignment-01"), reviews)
        self.assertEqual(
            reviews[("later-student", "Assignment-01")][0]["source"]["folder"],
            "first-student",
        )

    def test_matches_do_not_cross_assignments_or_flag_same_time_submissions(self):
        submitted_at = datetime(2026, 1, 1, tzinfo=timezone.utc)
        code = " ".join(f"token{index}" for index in range(25))
        submissions = [
            {
                "assignment_id": assignment,
                "content": code,
                "folder": folder,
                "path": f"Students/{folder}/{assignment}/main.py",
                "submitted_at": submitted_at,
            }
            for assignment, folder in (
                ("Assignment-01", "first-student"),
                ("Assignment-02", "later-student"),
            )
        ]

        self.assertEqual(find_reviews(submissions), {})

    def test_matches_do_not_compare_different_filenames(self):
        earlier = datetime(2026, 1, 1, tzinfo=timezone.utc)
        later = datetime(2026, 1, 2, tzinfo=timezone.utc)
        code = " ".join(f"token{index}" for index in range(25))
        submissions = [
            {
                "assignment_id": "Assignment-01",
                "content": code,
                "folder": folder,
                "path": f"Students/{folder}/Assignment-01/{filename}",
                "submitted_at": submitted_at,
            }
            for folder, filename, submitted_at in (
                ("first-student", "problem-one.java", earlier),
                ("later-student", "problem-two.java", later),
            )
        ]

        self.assertEqual(find_reviews(submissions), {})


if __name__ == "__main__":
    unittest.main()
