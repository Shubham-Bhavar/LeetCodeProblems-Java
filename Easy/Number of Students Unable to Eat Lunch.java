/*LeetCode 1700 – Number of Students Unable to Eat Lunch

Name: Shubham Bhavar

Approach

Use a Queue to simulate students' preferences and process sandwiches in order.

Steps

Add all students to a Queue.

Track the current sandwich using an index.

If the front student's preference matches, remove the student and move to the next sandwich.

Otherwise, move the student to the back of the Queue.

Stop when a complete rotation occurs without a match.

Return the number of students remaining.

Java Solution*/

import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public int countStudents(int[] students, int[] sandwiches) {

        Queue<Integer> queue = new LinkedList<>();

        for (int student : students) {
            queue.offer(student);
        }

        int index = 0;
        int count = 0;

        while (!queue.isEmpty() && count < queue.size()) {

            if (queue.peek() == sandwiches[index]) {
                queue.poll();
                index++;
                count = 0;
            } else {
                queue.offer(queue.poll());
                count++;
            }
        }

        return queue.size();
    }
}
