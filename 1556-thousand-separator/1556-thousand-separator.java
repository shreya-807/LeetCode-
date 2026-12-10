class Solution {
    public String thousandSeparator(int n) {
        StringBuilder sb = new StringBuilder();
        if (n == 0)
            return sb.append(0).toString();
        if (n < 1000) {
            while (n > 0) {
                int d = n % 10;
                sb.append(d);
                n /= 10;
            }
            return sb.reverse().toString();
        }
        int count = 0;
        while (n > 0) {
            int d = n % 10;
            sb.append(d);
            n /= 10;
            count++;
            if (count == 3 && n == 0) {
                return sb.reverse().toString();
            }
            if (count == 3) {
                sb.append('.');
                count = 0;
            }
        }
        return sb.reverse().toString();

    }
}