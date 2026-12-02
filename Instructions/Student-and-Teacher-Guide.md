# Section 48 Assignment Submission Guide

Step-by-step instructions for students and repository administrators using the shared Section 48 repository.

## 1. How the repository works

- `Students/<student-folder>/` contains one section for each registered or reserved student folder. Each section has a `README.md` with the student's submission checklist.
- `Instructions/ASSIGNMENTS.md` describes the assignment tasks and deadlines.
- `Admin/config/students.csv` maps GitHub usernames to student folders. `Admin/config/assignments.csv` defines assignment IDs, titles, deadlines, and required file counts.
- `.github/workflows/validate-pr.yml` checks pull requests. `.github/workflows/update-tracker.yml` regenerates `Admin/SUBMISSION_TRACKER.md` after student files are merged into `main`.
- A submission is counted only after its pull request is merged into `main`. Opening a pull request alone does not update the tracker.

### Visibility warning

This repository is currently public, so anyone can read all its files. Making it private limits access to invited repository members, but GitHub does not provide folder-level read permissions: every member who can read the repository can read every student's folder. Do not store passwords, private contact information, or other sensitive data here.

## 2. What students submit

Before starting, open `Students/<your-folder>/README.md` and `Instructions/ASSIGNMENTS.md`. Submit real, non-empty source files in the exact assignment folder. The `.gitkeep` files only keep empty folders visible; they are not submissions. Use clear filenames and the extension for your chosen language, such as `.cpp`, `.java`, or `.py`. Do not submit compiled binaries or ZIP archives.

### Assignment-01: CSES — due 2026-11-17

Submit **six source-code files** under `Students/<your-folder>/Assignment-01/`:

- Dice Combinations: greedy, top-down memoization DP, and bottom-up tabulation DP.
- Removing Digits: greedy, top-down memoization DP, and bottom-up tabulation DP.

Use the six filenames listed in your student `README.md`. Each file should be a standalone solution that reads the problem input and prints the answer. Explain the greedy choice and test cases where it may fail; do not claim a greedy approach is correct if it is not.

### Assignment-02: Graph types — due 2026-11-21

Submit **eight source-code files** under `Students/<your-folder>/Assignment-02/`, one for each graph type in `Instructions/ASSIGNMENTS.md`. Name them `graph_type_1.<ext>` through `graph_type_8.<ext>`. Each file should construct or represent the required direction, weight, and cycle properties and include a short explanatory comment.

### Assignment-03: Graph traversal — due 2026-11-28

Submit **four source-code files** under `Students/<your-folder>/Assignment-03/`:

- `leetcode_number_of_islands.<ext>`
- `leetcode_number_of_provinces.<ext>`
- `gfg_dfs_of_graph.<ext>`
- `gfg_connected_components.<ext>`

Use the platform's required function signature, or include a standalone driver and input handling. The individual student `README.md` has the full checklist and links.

### Assignment-04: BFS and DFS grid traversals — due 2026-12-01

Submit **four source-code files** under `Students/<your-folder>/Assignment-04/`:

- `gfg_number_of_islands_bfs.<ext>` — GeeksforGeeks Find the number of islands using BFS.
- `leetcode_flood_fill_bfs.<ext>` — LeetCode Flood Fill using BFS.
- `leetcode_number_of_enclaves_bfs.<ext>` — LeetCode Number of Enclaves using BFS.
- `leetcode_number_of_enclaves_dfs.<ext>` — LeetCode Number of Enclaves using DFS.

Use the platform's required function signature, or include a standalone driver and input handling. See `Instructions/ASSIGNMENTS.md` for problem links.

## 3. Student submission: step by step

1. Confirm your GitHub username and folder in `Admin/config/students.csv`, or ask the teacher to register/correct them before submitting.
2. Clone the repository and create a branch. Replace the placeholders with your own GitHub username and registered folder:

   ```sh
   git clone https://github.com/OG-SCARCE/SECTION-48-PROBLEM-DRIVEN-PROGRAMMING.git
   cd SECTION-48-PROBLEM-DRIVEN-PROGRAMMING
   git switch -c YOUR-USERNAME/Assignment-01
   ```

3. Add your files only inside your own folder and the correct assignment ID. Example:

   ```text
   Students/YOUR-FOLDER/Assignment-01/dice_combinations_memoization.cpp
   ```

4. Stage, commit, and push only that assignment:

   ```sh
   git add Students/YOUR-FOLDER/Assignment-01
   git commit -m "Submit Assignment-01"
   git push -u origin YOUR-USERNAME/Assignment-01
   ```

   If you do not have permission to push a branch to this repository, fork the public repository, push your branch to your fork, and open the pull request from your fork to this repository's `main` branch.

5. On GitHub, open a pull request with the base repository set to `OG-SCARCE/SECTION-48-PROBLEM-DRIVEN-PROGRAMMING` and the base branch set to `main`. Use the template at `.github/PULL_REQUEST_TEMPLATE.md`. Fill in your registered GitHub username, assignment ID, and student folder.
6. Wait for **Validate submission**. If it fails, read the check's message, correct your branch, and push again. The check validates your registration and changed file paths; it does not compile or judge the solution.
7. The teacher reviews the pull request. A submission counts only after the teacher merges it.

Submit one assignment per pull request where possible. Do not edit another student's folder, `Admin/` files, the tracker, or the assignment configuration.

## 4. Teacher/admin: prepare the repository

1. Register each student in `Admin/config/students.csv`. The GitHub username must exactly match the pull request author, and each folder must be unique and use the existing lowercase slug format. Do not guess usernames; verify them with the student.
2. Configure assignment IDs, deadlines, and required file counts in `Admin/config/assignments.csv`. Keep IDs identical to the assignment folder names, such as `Assignment-01`.
3. Keep task details and due dates in `Instructions/ASSIGNMENTS.md`; keep per-student file paths and naming instructions in each `Students/<folder>/README.md`.
4. In repository settings, enable GitHub Actions and set **Settings → Actions → General → Workflow permissions** to allow `GITHUB_TOKEN` read/write access to repository contents. The tracker workflow needs to commit the generated tracker.
5. Protect `main` by requiring pull requests and the **Validate submission** check. Because the tracker workflow pushes the generated file to `main`, make sure the repository's rules permit the GitHub Actions bot to make that tracker commit.
6. If GitHub shows a workflow run as awaiting maintainer approval, approve it from the Actions page. A paused workflow cannot update the tracker until it is approved.

## 5. Teacher/admin: review and merge a submission

1. Open the pull request and confirm the author is the registered student.
2. Check that the base branch is `main` and the pull request changes only files under `Students/<that-student-folder>/<valid-assignment-ID>/`.
3. Wait for **Validate submission** to pass. Do not merge if it fails. The validator rejects unregistered authors, wrong student folders, unknown assignment IDs, deleted/renamed files, empty files, and `.gitkeep` placeholders.
4. Review the **Files changed** tab. Check that the files match the assignment checklist and are readable. The automated check does not compile, execute, or assess correctness or originality; perform that review separately.
5. When satisfied and any required approval is present, click **Merge pull request** (or the merge option required by your branch rules). Do not merge work that has not passed the required check.
6. After merge, the tracker refreshes automatically. If it does not update, check **Actions → Update submission tracker** for a failed or pending run, then check `Admin/SUBMISSION_TRACKER.md`. Do not edit the generated tracker by hand.

## 6. How tracker status is calculated

- The tracker scans files on `main` under each registered student and assignment folder.
- Non-empty regular files count; `.gitkeep` does not. A folder with only placeholders remains **Pending**.
- Assignment cells show non-empty files submitted against the required file total. Partial work is **In progress**.
- Complete assignments show the exact time the required file count was reached; partial assignments show their first-file time. Times use the first-parent `main` commit committer timestamp and include its timezone offset.
- Named students are included; a missing GitHub username appears as `—` and must be verified before the student can submit. Unnamed reserved folders are excluded.
- Work submitted after the configured deadline is marked **Late**. Late submissions are included in submitted totals.
- The update workflow runs on relevant pushes to `main`. It does not count unmerged pull requests.

## 7. Troubleshooting

- **Validation says the author is not registered:** check spelling and casing of the GitHub username in `Admin/config/students.csv`.
- **Validation says the folder or assignment is wrong:** use the exact path `Students/<registered-folder>/<Assignment-ID>/`.
- **Validation rejects a file:** remove empty placeholders and submit non-empty regular files; do not delete or rename files in a submission pull request.
- **Merged assignment still shows Pending:** confirm actual non-empty files were merged under the correct path, then check whether the tracker workflow ran and succeeded. Check workflow approval and `GITHUB_TOKEN` write permissions if the run is paused or fails.
- **Need to rerun tracker:** a repository administrator can use **Actions → Update submission tracker → Run workflow**.
