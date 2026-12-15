
/*
 * Problem: 1047. Remove All Adjacent Duplicates In String
 *
 * Approach: Stack
 *
 * Description:
 * Remove adjacent duplicate characters until
 * no adjacent duplicates remain.
 *
 * Steps:
 * 1. Traverse each character.
 * 2. If stack top matches current character, pop.
 * 3. Otherwise, push current character.
 * 4. Build the final String from the stack.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.*;

class Solution {
    public String removeDuplicates(String s) {

        Stack<Character> stack = new Stack<>();

        for (char ch : s.toCharArray()) {

            if (!stack.isEmpty() && stack.peek() == ch) {
                stack.pop();
            } else {
                stack.push(ch);
            }
        }

        StringBuilder ans = new StringBuilder();

        for (char ch : stack) {
            ans.append(ch);
        }

        return ans.toString();
    }
}
