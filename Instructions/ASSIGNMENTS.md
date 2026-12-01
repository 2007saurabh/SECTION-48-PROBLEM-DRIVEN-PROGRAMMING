# Section 48 Assignments

Submit each assignment under your registered student folder, using the matching assignment ID:

```text
Students/<your-folder>/<assignment-id>/
```

Include source code files in each assignment folder. Keep each solution separate and use clear filenames.

## Assignment-01: CSES — due 2026-11-17

Submit six code files covering these two CSES problems:

- [Dice Combinations](https://cses.fi/problemset/task/1633/)
- [Removing Digits](https://cses.fi/problemset/task/1637/)

For **each problem**, provide an implementation using each of these approaches:

1. Greedy
2. Top-down dynamic programming with memoization
3. Bottom-up dynamic programming with tabulation

That is three implementations per problem, six files total. In each greedy solution, explain the choice rule and test it against cases where it may fail; do not claim it is correct unless it is.

## Assignment-02: Graph types — due 2026-11-21

Submit eight files, one example for each graph type below. Include a short explanation in each file (as a comment or accompanying text) of the properties represented.

| # | Direction | Weight | Cycle | Common name / example |
|---|---|---|---|---|
| 1 | Directed | Weighted | Cyclic | Weighted directed graph (for example, a weighted state machine) |
| 2 | Directed | Weighted | Acyclic | Weighted DAG (task scheduling or critical path) |
| 3 | Directed | Unweighted | Cyclic | Unweighted digraph (for example, a citation graph) |
| 4 | Directed | Unweighted | Acyclic | Unweighted DAG (build dependencies) |
| 5 | Undirected | Weighted | Cyclic | Weighted undirected graph (for example, a road network) |
| 6 | Undirected | Weighted | Acyclic | Weighted tree or forest (MST or phylogenetic tree) |
| 7 | Undirected | Unweighted | Cyclic | Unweighted undirected graph (for example, social friendships) |
| 8 | Undirected | Unweighted | Acyclic | Unweighted tree or forest (for example, a file-system hierarchy) |

## Assignment-03: Graph traversal — due 2026-11-28

Submit four code files, one solution for each problem:

- LeetCode: [Number of Islands](https://leetcode.com/problems/number-of-islands/)
- LeetCode: [Number of Provinces](https://leetcode.com/problems/number-of-provinces/)
- GeeksforGeeks: [DFS of Graph](https://www.geeksforgeeks.org/problems/depth-first-traversal-for-a-graph/1)
- GeeksforGeeks: Number of Connected Components / connected components in an undirected graph

Use clear filenames identifying the platform and problem. Include any required driver or input-handling code for your chosen platform.

## Assignment-04: BFS and DFS grid traversals — due 2026-12-01

Submit four code files under `Students/<your-folder>/Assignment-04/`:

1. `gfg_number_of_islands_bfs.<ext>` — GeeksforGeeks [Find the number of islands](https://www.geeksforgeeks.org/problems/find-the-number-of-islands/1), solved using breadth-first search (BFS).
2. `leetcode_flood_fill_bfs.<ext>` — LeetCode [Flood Fill](https://leetcode.com/problems/flood-fill/), solved using BFS.
3. `leetcode_number_of_enclaves_bfs.<ext>` — LeetCode [Number of Enclaves](https://leetcode.com/problems/number-of-enclaves/), solved using BFS.
4. `leetcode_number_of_enclaves_dfs.<ext>` — LeetCode [Number of Enclaves](https://leetcode.com/problems/number-of-enclaves/), solved using depth-first search (DFS).

Use the required function signature for each problem, or include a standalone driver and input handling. Keep each solution in a separate source file and use the extension for your chosen language.
