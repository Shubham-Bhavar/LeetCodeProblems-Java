
/*
Problem: Match Substring After Replacement

Approach: Character Mapping + Sliding Window

Steps:
1. Create a 2D boolean array to store character mappings.
2. Mark same characters as valid (no replacement).
3. Store all direct replacement mappings.
4. Check every possible substring position in s.
5. Compare each character of sub with the corresponding
   character in s using the mapping array.
6. If all characters match, return true.
7. Otherwise, return false.

Time Complexity: O(s.length * sub.length + 128 * 128)
Space Complexity: O(128 * 128)
*/

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        // can[a][b] = true if sub's char 'a' may match s's char 'b'
        boolean[][] can = new boolean[128][128];
        for (int i = 0; i < 128; i++) can[i][i] = true;      // no replacement
        for (char[] m : mappings) can[m[0]][m[1]] = true;    // one direct replacement

        // try every starting position in s
        for (int i = 0; i + sub.length() <= s.length(); i++) {
            int j = 0;
            while (j < sub.length() && can[sub.charAt(j)][s.charAt(i + j)]) j++;
            if (j == sub.length()) return true;
        }
        return false;
    }
}
