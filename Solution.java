import java.util.Stack;

public class Solution {
    public int longestValidParentheses(String s) {
        int maxLen = 0;
        Stack<Integer> stack = new Stack<>();
        
        // Push -1 as a base index for calculating valid substring lengths
        stack.push(-1);

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '(') {
                // Push the index of the opening bracket
                stack.push(i);
            } else {
                // Pop the previous index for a closing bracket
                stack.pop();

                if (stack.isEmpty()) {
                    // If empty, current ')' has no matching '(', so set it as the new base index
                    stack.push(i);
                } else {
                    // Valid substring found: current index minus the index at the top of the stack
                    maxLen = Math.max(maxLen, i - stack.peek());
                }
            }
        }

        return maxLen;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.longestValidParentheses("(()"));    // Output: 2
        System.out.println(sol.longestValidParentheses(")()())")); // Output: 4
        System.out.println(sol.longestValidParentheses(""));       // Output: 0
    }
}
