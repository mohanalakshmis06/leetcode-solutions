import java.util.Stack;

class Solution {
    public boolean backspaceCompare(String s, String t) {
        return removeCharacters(s).equals(removeCharacters(t));//Even wrapper classes & collections can be compared
    }

    // Helper method that replicates your inner Python function
    private Stack<Character> removeCharacters(String str) {
        Stack<Character> stack = new Stack<>();
        
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            
            if (ch == '#') {
                // If it's a backspace and the stack isn't empty, pop the last character
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            } else {
                // Otherwise, push the regular letter onto the stack
                stack.push(ch);
            }
        }
        return stack;
    }
}

