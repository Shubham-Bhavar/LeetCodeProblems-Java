/*
 * LeetCode 1796 - Second Largest Digit in a String
 *
 * Approach: String Traversal + Two Variables
 *
 * Find the two largest distinct digits in the string.
 * Ignore duplicate digits and non-digit characters.
 *
 * Return the second largest digit.
 * If it does not exist, return -1.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public int secondHighest(String s) {
        int largest = -1;
        int secondLargest = -1;

        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                int digit = ch - '0';

                if (digit > largest) {
                    secondLargest = largest;
                    largest = digit;
                } else if (digit < largest && digit > secondLargest) {
                    secondLargest = digit;
                }
            }
        }

        return secondLargest;
    }
}
