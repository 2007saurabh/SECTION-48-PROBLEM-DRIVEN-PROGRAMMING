# PDP Section 48 — Assignment Management System

## Assignment submission quick reference

[Download the step-by-step guide (PDF)](Instructions/Student-and-Teacher-Guide.pdf)

![GitHub Assignment Submission Guide](Instructions/github-assignment-submission-guide.png)

GitHub repository for Section 48 students to submit programming assignments by pull request. GitHub Actions checks submissions without running student code and updates the [submission tracker](Admin/SUBMISSION_TRACKER.md) from files merged into `main`.

The repository is organized into three main folders: [`Students/`](Students/) for student work, [`Instructions/`](Instructions/) for assignment details and notices, and [`Admin/`](Admin/) for configuration, scripts, and tracking. GitHub requires `.github/` to remain at the repository root for Actions and templates.

**This repository is currently public:** anyone can read its files. Even if made private, GitHub cannot restrict students to only their own folders; repository members can read the entire repository.

## For students

1. Open the repository and check that your GitHub username and assigned folder are registered by your teacher. If the repository is private, accept the invitation first.
2. Clone the repository and create a branch. Replace `YOUR-USERNAME` with your GitHub username:

   ```sh
   git clone https://github.com/OG-SCARCE/SECTION-48-PROBLEM-DRIVEN-PROGRAMMING.git
   cd SECTION-48-PROBLEM-DRIVEN-PROGRAMMING
   git switch -c YOUR-USERNAME/Assignment-01
   ```

3. Read the guide at `Students/your-folder/README.md`, then put your work inside your registered folder and the assignment folder, for example `Students/your-folder/Assignment-01/solution.java`. You may include source code, PDFs, and other assignment-related files. Do not edit another student's folder or the configuration files.
4. Add, commit, and push your work:

   ```sh
   git add Students/your-folder/Assignment-01
   git commit -m "Submit Assignment-01"
   git push -u origin YOUR-USERNAME/Assignment-01
   ```

5. On GitHub, open a pull request from your branch to `main`. Use the [pull request template](.github/PULL_REQUEST_TEMPLATE.md), then wait for the **Validate submission** check.
6. If validation fails, open the failed check for its explanation. Correct the folder, assignment ID, or files on the same branch, commit, and push again. The check validates paths and registration only; it does not compile or execute your files.
7. A submission counts only after the teacher reviews and merges the pull request. Open, closed, and rejected pull requests do not count.

## For teachers and repository administrators

### Register students

Edit [`Admin/config/students.csv`](Admin/config/students.csv). It contains 44 student entries with unique folder names: 41 fully registered students, 2 named students awaiting verified GitHub usernames, and 1 empty reserved slot. Fill in each student's name and verified username, keeping usernames and folders unique. Add another row and create its matching `Students/<folder>/` directory when registering more students. This repository is currently public, so do not store sensitive information here.

The registered GitHub username must match the pull request author's GitHub account. Folder names are not usernames and can be changed to your preferred naming convention, provided the CSV and directory agree.

### Configure assignments and deadlines

Edit [`Admin/config/assignments.csv`](Admin/config/assignments.csv) to add, change, or remove assignments. Keep assignment IDs unique and use IDs that are safe as folder names, such as `Assignment-04`. Put deadlines in `YYYY-MM-DD` format (UTC calendar date); leave a deadline blank until it is set. Set `required_files` to the number of files expected for each assignment. Assignment IDs, titles, deadlines, and required file counts are read from this CSV.

The current student-facing assignment requirements are documented in [`Instructions/ASSIGNMENTS.md`](Instructions/ASSIGNMENTS.md). Update that file when changing the work students are expected to submit.

### Invite students and review submissions

Invite students through **Settings → Collaborators** (or the organization’s access controls) if needed. Remember that access is repository-wide, not folder-specific. Review the **Validate submission** check and the pull request diff before merging. The check does not assess correctness, originality, or compile/run student work; do that review separately. Do not merge a failed check.

### Monitor submissions

[`Admin/SUBMISSION_TRACKER.md`](Admin/SUBMISSION_TRACKER.md) is regenerated when assignment/student configuration or student files change on `main`, and is also refreshed hourly at the start of each hour (UTC). The workflow commits the tracker only when its generated content differs, so hourly runs that find no changes do not create commits. It lists every named student and reports each assignment's non-empty file count against the required total and the exact completion timestamp (or first-file timestamp for partial work), including timezone. Partial assignments are marked In progress; Submitted and Late both count as completed submissions. Students without verified GitHub usernames appear with `—` and cannot submit until registered; unnamed reserved rows are excluded.

## GitHub settings to configure manually

- Consider making the repository **Private** to restrict access to the repository, while remembering that all repository members can still read every student folder.
- Protect `main`: require pull requests, require the **Validate submission** status check, and consider requiring teacher approval and dismissing stale approvals. Disallow force pushes and deletion. Decide deliberately whether administrators may bypass these rules.
- Under **Settings → Actions → General → Workflow permissions**, allow the repository `GITHUB_TOKEN` to read and write contents so the tracker workflow can commit its generated file. The validation workflow itself only has read access.
- Ensure Actions are enabled and students can open pull requests under your repository/organization policies.

**Important permission limitation:** GitHub repository access is not folder-specific. Anyone with write access can generally modify any branch and propose changes to any student's folder; this validator checks pull-request paths but does not prevent direct pushes, other branches, or bypasses of repository permissions and branch protection. The safest practical arrangement is to give students read-only access and permit private forks/pull requests if your GitHub plan and organization policy support that workflow, while keeping write access with teachers. Test private-fork pull requests and Actions permissions before relying on them. If students must have write access to this repository, protect `main` and review all proposed changes, but recognize that this still is not per-folder access control.

## Automation and safety

- `validate-pr.yml` runs `Admin/scripts/validate_submission.py` for pull requests targeting `main` using `pull_request_target`, so the workflow and validator come from the trusted base revision. It fetches the PR ref only to inspect changed Git paths; student files are never checked out or executed. Keep this workflow limited to trusted validation steps.
- `update-tracker.yml` runs for changes to student files or either CSV in `Admin/config/` on `main`, runs hourly, and can also be started manually. It runs `Admin/scripts/update_tracker.py` and only commits the tracker if its generated content changed.
- The validation workflow grants only `contents: read`; the tracker workflow needs `contents: write`. Tracker-only commits do not match its path filters, so they do not start a tracker loop.
- The tracker is based on merged files present on `main`, not on pull request state. Configure branch protection and required checks separately; repository permissions remain the ultimate security boundary.
