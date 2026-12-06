/*# LeetCode 2097 – Valid Arrangement of Pairs

**Name:** Shubham Bhavar

### Approach
Use a Directed Graph with an Adjacency List and Hierholzer's Algorithm to find an Eulerian Path.

### Steps
1. Build the adjacency list using a HashMap.
2. Calculate In-Degree and Out-Degree for every vertex.
3. Find the starting vertex where Out-Degree = In-Degree + 1.
4. Apply iterative DFS using a Stack.
5. Add edges to the result after exploring all outgoing edges.
6. Reverse the result to obtain the valid arrangement.

### Java Solution

```java*/
import java.util.*;

class Solution {

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Stack<Integer>> graph = new HashMap<>();

        Map<Integer, Integer> inDegree = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();

        // Build directed graph
        for (int[] pair : pairs) {

            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k -> new Stack<>()).push(v);

            outDegree.put(u, outDegree.getOrDefault(u, 0) + 1);
            inDegree.put(v, inDegree.getOrDefault(v, 0) + 1);
        }

        // Find starting vertex
        int start = pairs[0][0];

        for (int node : outDegree.keySet()) {

            if (outDegree.get(node) - inDegree.getOrDefault(node, 0) == 1) {
                start = node;
                break;
            }
        }

        // Hierholzer's Algorithm
        Stack<Integer> stack = new Stack<>();
        List<Integer> path = new ArrayList<>();

        stack.push(start);

        while (!stack.isEmpty()) {

            int node = stack.peek();

            if (graph.containsKey(node) && !graph.get(node).isEmpty()) {

                int next = graph.get(node).pop();
                stack.push(next);

            } else {

                path.add(stack.pop());
            }
        }

        // Reverse the path
        Collections.reverse(path);

        // Build answer
        int[][] result = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {

            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }
}
