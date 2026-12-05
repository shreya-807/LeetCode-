class Solution {
    public String reversePrefix(String word, char ch) {
        int i = 0;
        int j = 0;
        while (i < word.length() && word.charAt(i) != ch) {
            i++;
        }
        if (i == word.length())
            return word;
        j = i+1;

        StringBuilder sb = new StringBuilder();
        while (i >= 0) {
            sb.append(word.charAt(i));
            i--;
        }
        while (j < word.length()) {
            sb.append(word.charAt(j));
            j++;
        }
        return sb.toString();
    }
}