class Solution {
    public String removeStars(String s) {
        Stack<Character> stack = new Stack<>();
        if (s.length() != 0) {
            stack.push(s.charAt(0));
        }
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == '*')
                stack.pop();
            else
                stack.push(s.charAt(i));
        }
 StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) {
            sb.append(stack.pop());
        }
        return sb.reverse().toString();
    }
}