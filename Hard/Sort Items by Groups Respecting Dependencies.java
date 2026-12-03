 /*
  * Name: Shubham Bhavar
  * Problem: LeetCode 1203 - Sort Items by Groups Respecting Dependencies
  *
  * Approach:
  * Topological Sort using Kahn's Algorithm.
  *
  * Steps:
  * 1. Assign unique groups to ungrouped items.
  * 2. Create Item Graph and Group Graph.
  * 3. Calculate indegree for both graphs.
  * 4. Perform Topological Sort on both graphs.
  * 5. Group items according to their group order.
  *
  * Time Complexity: O(N + M + E)
  * Space Complexity: O(N + M + E)
  * E = Total number of dependencies.
  */

class Solution {

    // Kahn's Algorithm - Topological Sort
    private List<Integer> topologicalSort(
            List<List<Integer>> graph, int[] indegree) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        // Add nodes having indegree 0
        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {

            int node = queue.poll();
            result.add(node);

            for (int next : graph.get(node)) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        // Cycle detection
        if (result.size() != indegree.length) {
            return new ArrayList<>();
        }

        return result;
    }

    public int[] sortItems(
            int n, int m, int[] group,
            List<List<Integer>> beforeItems) {

        // Step 1: Assign unique groups to ungrouped items
        int totalGroups = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = totalGroups;
                totalGroups++;
            }
        }

        // Step 2: Create two graphs
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < totalGroups; i++) {
            groupGraph.add(new ArrayList<>());
        }

        // Step 3: Create indegree arrays
        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[totalGroups];

        // Step 4: Build both graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                // Item dependency
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                // Group dependency
                if (group[prev] != group[i]) {

                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 5: Topological Sort of Group Graph
        List<Integer> groupOrder =
                topologicalSort(groupGraph, groupIndegree);

        if (groupOrder.size() != totalGroups) {
            return new int[0];
        }

        // Step 6: Topological Sort of Item Graph
        List<Integer> itemOrder =
                topologicalSort(itemGraph, itemIndegree);

        if (itemOrder.size() != n) {
            return new int[0];
        }

        // Step 7: Store ordered items group-wise
        List<List<Integer>> itemsByGroup = new ArrayList<>();

        for (int i = 0; i < totalGroups; i++) {
            itemsByGroup.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            itemsByGroup.get(group[item]).add(item);
        }

        // Step 8: Build final answer using group order
        int[] answer = new int[n];
        int index = 0;

        for (int g : groupOrder) {

            for (int item : itemsByGroup.get(g)) {
                answer[index] = item;
                index++;
            }
        }

        return answer;
    }
}
