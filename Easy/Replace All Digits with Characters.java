/*
 * Problem: Replace All Digits with Characters
 *
 * Approach: Character Arithmetic
 *
 * Description:
 * Replace every digit with a character obtained by
 * shifting the previous character by the digit value.
 *
 * Steps:
 * 1. Convert the string into a character array.
 * 2. Traverse odd indices.
 * 3. Convert the digit character into an integer.
 * 4. Add the digit to the previous character.
 * 5. Convert the character array back into a string.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

class Solution {
    public String replaceDigits(String s) {

        char[] arr = s.toCharArray();

        for (int i = 0; i < arr.length - 1; i += 2) {

            char ch = arr[i];
            int digit = arr[i + 1] - '0';

            arr[i + 1] = (char)(ch + digit);
        }

        return new String(arr);
    }
}
