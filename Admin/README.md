# Admin files

This folder contains repository management resources:

- `config/students.csv` — student names, GitHub usernames, and folder mappings.
- `config/assignments.csv` — assignment IDs, titles, deadlines, and required file counts.
- `scripts/` — submission validation and tracker generation.
- `SUBMISSION_TRACKER.md` — generated submission status report.

The tracker workflow runs after assignment files are merged into `main` and refreshes the report here. All current assignment deadlines are December 5, 2026; submissions completed after midnight at the start of December 6 (Asia/Kolkata) are marked **Late**. Similarity review is disabled; the tracker reports submission status only.

The GitHub Actions workflows remain in the root `.github/workflows/` directory, as required by GitHub. They run the scripts in `Admin/scripts/` and update the tracker here.
