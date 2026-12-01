import java.util.*;

class leetcode_number_of_provinces {

    // BFS over the adjacency matrix, one queue per new province.
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] reached = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();
        int groups = 0;

        for (int start = 0; start < n; start++) {
            if (reached[start]) continue;
            groups++;
            reached[start] = true;
            queue.offer(start);

            while (!queue.isEmpty()) {
                int city = queue.poll();
                for (int other = 0; other < n; other++) {
                    if (isConnected[city][other] == 1 && !reached[other]) {
                        reached[other] = true;
                        queue.offer(other);
                    }
                }
            }
        }
        return groups;
    }
}
