class Solution {
    public static Character fn(Character a, int n) {
        int c = a;
        int f = c + n;
        return (char) f;
    }

    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length() ; i++) {
            if (Character.isLetter(s.charAt(i))) {
                sb.append(s.charAt(i));
            } else
                  sb.append(fn(s.charAt(i - 1), s.charAt(i) - '0'));
        }
        return sb.toString();
    }
}