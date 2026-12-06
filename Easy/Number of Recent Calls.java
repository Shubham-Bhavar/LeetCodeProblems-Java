/*LeetCode 933 – Number of Recent Calls

Name: Shubham Bhavar

Approach

Queue (FIFO) is used to maintain timestamps within the last 3000 milliseconds.

Steps

Initialize an empty Queue.

Add the new timestamp using offer(t).

Remove timestamps smaller than t - 3000.

Return the current Queue size.

Java Solution*/

import java.util.LinkedList;
import java.util.Queue;

class RecentCounter {

    private Queue<Integer> queue;

    public RecentCounter() {
        queue = new LinkedList<>();
    }

    public int ping(int t) {

        // Add the new timestamp
        queue.offer(t);

        // Remove outdated timestamps
        while (!queue.isEmpty() && queue.peek() < t - 3000) {
            queue.poll();
        }

        // Return requests in the last 3000 ms
        return queue.size();
    }
}
