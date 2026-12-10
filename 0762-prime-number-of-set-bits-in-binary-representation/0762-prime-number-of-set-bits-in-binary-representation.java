class Solution {
    public static int fn(int n) {
        int count = 0;
        while (n > 0) {
            if (n % 2 == 1)
                count++;
            n /= 2;
        }
        return count;
    }

    public static boolean isPrime(int n) {

        if (n <= 1) {
        return false; 
    }

        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public int countPrimeSetBits(int left, int right) {
        int ans = 0;
        for (int i = left; i <= right; i++) {
            if (isPrime(fn(i)))
                ans++;
        }
        return ans;
    }
}