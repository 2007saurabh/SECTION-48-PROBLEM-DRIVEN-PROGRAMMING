// ==========================================
// 1. graph_type_1.java
// Directed + Weighted + Cyclic
// Example: Weighted State Machine
// Cycle: 0 -> 1 -> 2 -> 0
// ==========================================

import java.util.*;

public class graph_type_1 {
    public static void main(String[] args) {
        int V = 3;

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++)
            adj.add(new ArrayList<>());

        adj.get(0).add(new int[]{1, 5});
        adj.get(1).add(new int[]{2, 3});
        adj.get(2).add(new int[]{0, 2});

        for (int i = 0; i < V; i++) {
            System.out.print(i + " -> ");
            for (int[] e : adj.get(i))
                System.out.print("(" + e[0] + ", " + e[1] + ") ");
            System.out.println();
        }
    }
}


// ==========================================
// 2. graph_type_2.java
// Directed + Weighted + Acyclic
// Example: Task Scheduling
// No cycle exists (DAG).
// ==========================================

import java.util.*;

public class graph_type_2 {
    public static void main(String[] args) {
        int V = 4;

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++)
            adj.add(new ArrayList<>());

        adj.get(0).add(new int[]{1, 5});
        adj.get(0).add(new int[]{2, 3});
        adj.get(1).add(new int[]{3, 2});
        adj.get(2).add(new int[]{3, 4});

        for (int i = 0; i < V; i++) {
            System.out.print(i + " -> ");
            for (int[] e : adj.get(i))
                System.out.print("(" + e[0] + ", " + e[1] + ") ");
            System.out.println();
        }
    }
}


// ==========================================
// 3. graph_type_3.java
// Directed + Unweighted + Cyclic
// Example: Citation Network
// Cycle: 0 -> 1 -> 2 -> 0
// ==========================================

import java.util.*;

public class graph_type_3 {
    public static void main(String[] args) {
        int V = 3;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++)
            adj.add(new ArrayList<>());

        adj.get(0).add(1);
        adj.get(1).add(2);
        adj.get(2).add(0);

        for (int i = 0; i < V; i++)
            System.out.println(i + " -> " + adj.get(i));
    }
}


// ==========================================
// 4. graph_type_4.java
// Directed + Unweighted + Acyclic
// Example: Build Dependencies
// No cycle exists (DAG).
// ==========================================

import java.util.*;

public class graph_type_4 {
    public static void main(String[] args) {
        int V = 4;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++)
            adj.add(new ArrayList<>());

        adj.get(0).add(1);
        adj.get(0).add(2);
        adj.get(1).add(3);
        adj.get(2).add(3);

        for (int i = 0; i < V; i++)
            System.out.println(i + " -> " + adj.get(i));
    }
}


// ==========================================
// 5. graph_type_5.java
// Undirected + Weighted + Cyclic
// Example: Road Network
// Cycle: 0 - 1 - 2 - 0
// ==========================================

import java.util.*;

public class graph_type_5 {
    public static void main(String[] args) {
        int V = 3;

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++)
            adj.add(new ArrayList<>());

        adj.get(0).add(new int[]{1, 5});
        adj.get(1).add(new int[]{0, 5});

        adj.get(1).add(new int[]{2, 3});
        adj.get(2).add(new int[]{1, 3});

        adj.get(2).add(new int[]{0, 4});
        adj.get(0).add(new int[]{2, 4});

        for (int i = 0; i < V; i++) {
            System.out.print(i + " -> ");
            for (int[] e : adj.get(i))
                System.out.print("(" + e[0] + ", " + e[1] + ") ");
            System.out.println();
        }
    }
}


// ==========================================
// 6. graph_type_6.java
// Undirected + Weighted + Acyclic
// Example: Weighted Tree
// No cycle exists.
// ==========================================

import java.util.*;

public class graph_type_6 {
    public static void main(String[] args) {
        int V = 4;

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++)
            adj.add(new ArrayList<>());

        adj.get(0).add(new int[]{1, 5});
        adj.get(1).add(new int[]{0, 5});

        adj.get(0).add(new int[]{2, 3});
        adj.get(2).add(new int[]{0, 3});

        adj.get(1).add(new int[]{3, 2});
        adj.get(3).add(new int[]{1, 2});

        for (int i = 0; i < V; i++) {
            System.out.print(i + " -> ");
            for (int[] e : adj.get(i))
                System.out.print("(" + e[0] + ", " + e[1] + ") ");
            System.out.println();
        }
    }
}


// ==========================================
// 7. graph_type_7.java
// Undirected + Unweighted + Cyclic
// Example: Social Friendship Network
// Cycle: 0 - 1 - 2 - 0
// ==========================================

import java.util.*;

public class graph_type_7 {
    public static void main(String[] args) {
        int V = 3;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++)
            adj.add(new ArrayList<>());

        adj.get(0).add(1);
        adj.get(1).add(0);

        adj.get(1).add(2);
        adj.get(2).add(1);

        adj.get(2).add(0);
        adj.get(0).add(2);

        for (int i = 0; i < V; i++)
            System.out.println(i + " -> " + adj.get(i));
    }
}


// ==========================================
// 8. graph_type_8.java
// Undirected + Unweighted + Acyclic
// Example: File System Hierarchy
// No cycle exists. It is a tree.
// ==========================================

import java.util.*;

public class graph_type_8 {
    public static void main(String[] args) {
        int V = 4;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++)
            adj.add(new ArrayList<>());

        adj.get(0).add(1);
        adj.get(1).add(0);

        adj.get(0).add(2);
        adj.get(2).add(0);

        adj.get(1).add(3);
        adj.get(3).add(1);

        for (int i = 0; i < V; i++)
            System.out.println(i + " -> " + adj.get(i));
    }
}
