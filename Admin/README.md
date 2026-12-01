# Admin files

This folder contains repository management resources:

- `config/students.csv` — student names, GitHub usernames, and folder mappings.
- `config/assignments.csv` — assignment IDs, titles, deadlines, and required file counts.
- `scripts/` — submission validation, source similarity checks, and tracker generation.
- `SUBMISSION_TRACKER.md` — generated submission status report.

The tracker workflow runs after assignment files are merged into `main` and refreshes the report here. It compares the latest source file contents with earlier submissions for the same assignment and filename, so edits to a submitted file are reflected in the next tracker update. Submission times remain the first-add timestamps. The score weights formatting-preserving whole-file text similarity at 60% and comment-insensitive code-token similarity (including identifiers) at 40%. Matches at or above 94% (with at least 20 tokens) appear in a separate review table with both students' submission times. Akshat Bhardwaj and Pragati Rungta are excluded from both sides of all comparisons. Similarity is not proof of misconduct; no student is automatically labeled a cheater.

The GitHub Actions workflows remain in the root `.github/workflows/` directory, as required by GitHub. They run the scripts in `Admin/scripts/` and update the tracker here.
