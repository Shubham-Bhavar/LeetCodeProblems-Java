/*
 * Problem: Total Appeal of A String
 *
 * Description:
 * Calculate the sum of the appeal of all non-empty
 * substrings of a given string. The appeal of a
 * substring is the number of distinct characters in it.
 *
 * Approach:
 * 1. Use a frequency-position array to track the last
 *    occurrence of each character.
 * 2. Calculate each character's contribution using:
 *    (i - last[ch]) * (n - i)
 * 3. Update the last occurrence after calculating
 *    the contribution.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public long appealSum(String s) {

        int n = s.length();
        long ans = 0;

        int[] last = new int[26];
        Arrays.fill(last, -1);

        for (int i = 0; i < n; i++) {

            int ch = s.charAt(i) - 'a';

            ans += (long)(i - last[ch]) * (n - i);

            last[ch] = i;
        }

        return ans;
    }
}