class Solution {
    public String toHex(int num) {
        if (num == 0) {
            return "0";
        }
        
        StringBuilder sb = new StringBuilder();
        long n = num;
        if (n < 0) {
            n = (long) Math.pow(2, 32) + n; 
        }
        
        while (n > 0) {
            long d = n % 16;
            if (d > 9) {
                if (d == 10)
                    sb.append('a');
                else if (d == 11)
                    sb.append('b');
                else if (d == 12)
                    sb.append('c');
                else if (d == 13)
                    sb.append('d');
                else if (d == 14)
                    sb.append('e');
                else if (d == 15)
                    sb.append('f');
            } else {
                sb.append(d);
            }
            n /= 16;
        }
        
        return sb.reverse().toString();
    }
}
