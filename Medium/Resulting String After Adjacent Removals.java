/*
 * Name: Shubham Bhavar
 * Problem: LeetCode 3561 - Resulting String After Adjacent Removals
 * Approach: Stack
 *
 * Steps:
 * 1. Traverse each character of the string.
 * 2. If stack is empty, push the character.
 * 3. Compare current character with stack top.
 * 4. If characters are consecutive, pop the top.
 * 5. Otherwise, push the current character.
 * 6. Build and return the resulting string.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */

class Solution {
    public String resultingString(String s) {

        Stack<Character> stack = new Stack<>();

        for (char ch : s.toCharArray()) {

            if (stack.isEmpty()) {
                stack.push(ch);
            }
            else {
                char top = stack.peek();

                if (Math.abs(top - ch) == 1 ||
                    Math.abs(top - ch) == 25) {

                    stack.pop();
                }
                else {
                    stack.push(ch);
                }
            }
        }

        StringBuilder result = new StringBuilder();

        for (char ch : stack) {
            result.append(ch);
        }

        return result.toString();
    }
}
