
/*
Problem: Evaluate Reverse Polish Notation

Approach: Stack

Steps:
1. Create a Stack to store integer values.
2. Traverse each token in the array.
3. If token is a number, convert it into integer and push.
4. If token is an operator, pop two numbers.
5. Perform the required operation.
6. Push the result back into the stack.
7. Return the final stack element.

Time Complexity: O(n)
Space Complexity: O(n)
*/

import java.util.Stack;

class Solution {
    public int evalRPN(String[] tokens) {

        Stack<Integer> st = new Stack<>();

        for(String token : tokens) {

            if(token.equals("+")) {
                int b = st.pop();
                int a = st.pop();
                st.push(a + b);
            }

            else if(token.equals("-")) {
                int b = st.pop();
                int a = st.pop();
                st.push(a - b);
            }

            else if(token.equals("*")) {
                int b = st.pop();
                int a = st.pop();
                st.push(a * b);
            }

            else if(token.equals("/")) {
                int b = st.pop();
                int a = st.pop();
                st.push(a / b);
            }

            else {
                st.push(Integer.parseInt(token));
            }
        }

        return st.pop();
    }
}
