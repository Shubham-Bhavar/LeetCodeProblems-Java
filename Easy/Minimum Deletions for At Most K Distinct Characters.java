```java
/*
 * Problem: Minimum Deletions for At Most K Distinct Characters
 *
 * Description:
 * Given a string s and an integer k, find the minimum
 * number of character deletions required so that the
 * string contains at most k distinct characters.
 *
 * Approach:
 * 1. Count the frequency of each character using an array.
 * 2. Count the number of distinct characters.
 * 3. Sort the frequency array.
 * 4. Remove characters with the smallest non-zero frequencies
 *    until at most k distinct characters remain.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        int distinct = 0;

        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        if (distinct <= k) {
            return 0;
        }

        Arrays.sort(freq);

        int count = 0;
        int remove = distinct - k;

        for (int i = 0; i < 26 && remove > 0; i++) {
            if (freq[i] > 0) {
                count += freq[i];
                remove--;
            }
        }

        return count;
    }
}
```
