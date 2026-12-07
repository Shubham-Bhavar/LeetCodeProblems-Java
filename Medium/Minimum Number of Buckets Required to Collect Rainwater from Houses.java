/*
Name: Shubham Bhavar

Problem:
Minimum Number of Buckets Required to Collect Rainwater from Houses.

Meaning:
H = House
. = Empty Space
B = Bucket

Every house must have a bucket on its
left or right side.

Find the minimum number of buckets required.
If it is impossible, return -1.

Approach:
Greedy Algorithm

Explanation:
We traverse the string from left to right.
For every house:
1. If a bucket already exists on the left,
   skip that house.
2. Otherwise, prefer placing a bucket on
   the right side.
3. If the right side is unavailable,
   place it on the left side.
4. If neither side is available,
   return -1.

Steps:
1. Convert String into Character Array.
2. Traverse every character.
3. Check whether the current character is 'H'.
4. Check left and right positions.
5. Place bucket wherever possible.
6. Increment bucket count.
7. Return the final count.

Time Complexity: O(N)
Space Complexity: O(N)
*/

class Solution {
    public int minimumBuckets(String street) {

        int count = 0;
        int n = street.length();

        char[] arr = street.toCharArray();

        for (int i = 0; i < n; i++) {

            if (arr[i] == 'H') {

                // Bucket already exists on left
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }

                // Prefer placing bucket on right
                else if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    count++;
                }

                // Otherwise place bucket on left
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    count++;
                }

                // No valid position available
                else {
                    return -1;
                }
            }
        }

        return count;
    }
}