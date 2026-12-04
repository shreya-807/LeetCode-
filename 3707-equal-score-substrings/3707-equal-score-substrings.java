class Solution {
    public boolean scoreBalance(String s) {
        int[] prefix = new int[s.length()];
        int n = s.length();
        prefix[0] = s.charAt(0) - 96;
        for (int i = 1; i < s.length(); i++) {
            prefix[i] = prefix[i - 1] + s.charAt(i) - 96;
        }
        int[] suffix = new int[s.length()];
        suffix[n - 1] = s.charAt(n - 1) - 96;
        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + s.charAt(i) - 96;
        }
        for (int i = 0; i < n - 1; i++) {
            if (prefix[i] == suffix[i + 1])
                return true;
        }
        return false;
    }
}