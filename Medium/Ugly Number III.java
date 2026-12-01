
/*
 * Problem: 1201. Ugly Number III
 *
 * Approach: Binary Search + Inclusion-Exclusion Principle
 *
 * Steps:
 * 1. Calculate LCM of a, b, c.
 * 2. Binary search for the nth ugly number.
 * 3. Count numbers divisible by a, b, or c up to mid.
 * 4. Use Inclusion-Exclusion to avoid counting duplicates.
 * 5. Find the smallest mid whose count is at least n.
 *
 * Time Complexity: O(log(2 * 10^9) * log(max(a, b, c)))
 * Space Complexity: O(1)
 */

class Solution {

    public int nthUglyNumber(int n, int a, int b, int c) {

        long ab = lcm(a, b);
        long ac = lcm(a, c);
        long bc = lcm(b, c);
        long abc = lcm(ab, c);

        long low = 1;
        long high = 2000000000L;

        while (low < high) {
            long mid = low + (high - low) / 2;

            long count = mid / a + mid / b + mid / c
                       - mid / ab - mid / ac - mid / bc
                       + mid / abc;

            if (count >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
}
