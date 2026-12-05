/*
 * Name: Shubham Bhavar
 * Problem: LeetCode 155 - Min Stack
 * Approach: Two Stacks
 *
 * Steps:
 * 1. Push element into the main stack.
 * 2. Maintain minimum values in minStack.
 * 3. Pop from both stacks when removing an element.
 * 4. Return the top element using top().
 * 5. Return minimum element using getMin().
 *
 * Time Complexity: O(1) for all operations
 * Space Complexity: O(N)
 */

class MinStack {

    Stack<Integer> stack;
    Stack<Integer> minStack;

    public MinStack() {
        stack = new Stack<>();
        minStack = new Stack<>();
    }

    public void push(int val) {
        stack.push(val);

        if (minStack.isEmpty() || val <= minStack.peek()) {
            minStack.push(val);
        }
    }

    public void pop() {
        int removed = stack.pop();

        if (removed == minStack.peek()) {
            minStack.pop();
        }
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return minStack.peek();
    }
}
