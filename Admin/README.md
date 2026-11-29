# Admin files

This folder contains repository management resources:

- `config/students.csv` — student names, GitHub usernames, and folder mappings.
- `config/assignments.csv` — assignment IDs, titles, deadlines, and required file counts.
- `scripts/` — submission validation and tracker generation.
- `SUBMISSION_TRACKER.md` — generated submission status report.

The GitHub Actions workflows remain in the root `.github/workflows/` directory, as required by GitHub. They run the scripts in `Admin/scripts/` and update the tracker here.
