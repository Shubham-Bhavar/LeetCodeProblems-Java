
/*
 * Name: Smallest String With Swaps
 * LeetCode: 1202
 * Difficulty: Medium
 *
 * Approach:
 * Disjoint Set Union (DSU) + HashMap + PriorityQueue
 *
 * Steps:
 * 1. Initialize parent array for all indices.
 * 2. Use Union-Find to connect swappable indices.
 * 3. Group characters by their connected component root.
 * 4. Store characters in a PriorityQueue (ascending order).
 * 5. Build the lexicographically smallest string.
 *
 * Time Complexity: O(N log N + M * α(N))
 * Space Complexity: O(N)
 *
 * N = String length
 * M = Number of pairs
 */

import java.util.*;

class Solution {

    int[] parent;

    // Find root using Path Compression
    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    // Connect two components
    void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA != rootB) {
            parent[rootB] = rootA;
        }
    }

    public String smallestStringWithSwaps(
        String s, List<List<Integer>> pairs) {

        int n = s.length();
        parent = new int[n];

        // Initialize parent array
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Connect all swappable indices
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // Group characters by component root
        Map<Integer, PriorityQueue<Character>> map =
            new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i);

            map.putIfAbsent(root, new PriorityQueue<>());
            map.get(root).offer(s.charAt(i));
        }

        // Build lexicographically smallest string
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(i);
            result.append(map.get(root).poll());
        }

        return result.toString();
    }
}
