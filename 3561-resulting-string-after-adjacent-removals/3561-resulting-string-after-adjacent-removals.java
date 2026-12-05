class Solution {
    public String resultingString(String s) {
        int top = 0;
        Stack<Character> stack = new Stack<>();
        stack.push(s.charAt(0));
        for (int i = 1; i < s.length(); i++) {
            if (!stack.isEmpty()) {
                top = stack.peek() - 'a';
                if (top == (s.charAt(i) - 'a' - 1) || top - 1 == s.charAt(i) - 'a') {
                    stack.pop();
                } else if (top == 0 && s.charAt(i) - 'a' == 25) {
                    stack.pop();
                } else if (top == 25 && s.charAt(i) - 'a' == 0) {
                    stack.pop();
                } else {
                    stack.push(s.charAt(i));
                }
            } else {
                stack.push(s.charAt(i));
            }
        }
        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) {
            sb.append(stack.pop());
        }
        return sb.reverse().toString();
    }
}
