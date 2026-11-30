# Admin files

This folder contains repository management resources:

- `config/students.csv` — student names, GitHub usernames, and folder mappings.
- `config/assignments.csv` — assignment IDs, titles, deadlines, and required file counts.
- `scripts/` — submission validation, source similarity checks, and tracker generation.
- `SUBMISSION_TRACKER.md` — generated submission status report.

The tracker workflow runs after assignment files are merged into `main` and refreshes the report here. It compares each source file's original merged version with earlier submissions for the same assignment and filename. Matches above 75% (with at least 20 tokens) appear in a separate review table with both students' submission times. Similarity is not proof of misconduct; no student is automatically labeled a cheater.

The GitHub Actions workflows remain in the root `.github/workflows/` directory, as required by GitHub. They run the scripts in `Admin/scripts/` and update the tracker here.
