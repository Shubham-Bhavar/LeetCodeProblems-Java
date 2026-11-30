
/*
 * Problem: 686. Repeated String Match
 *
 * Approach: String Repetition
 *
 * Steps:
 * 1. Keep appending string a until the length
 *    of the repeated string is at least b.length().
 * 2. Check whether b is a substring.
 * 3. If not found, append a one more time.
 * 4. Check again. If still not found, return -1.
 *
 * Time Complexity: O((|a| + |b|) * |b|) worst case
 * Space Complexity: O(|a| + |b|)
 */

class Solution {
    public int repeatedStringMatch(String a, String b) {
        StringBuilder sb = new StringBuilder();
        int count = 0;

        while (sb.length() < b.length()) {
            sb.append(a);
            count++;
        }

        if (sb.toString().contains(b)) {
            return count;
        }

        sb.append(a);
        count++;

        if (sb.toString().contains(b)) {
            return count;
        }

        return -1;
    }
}
