class Solution {
    public static boolean fn(int n) {
        int temp = n;
        while (temp > 0) {
            int d = temp % 10;
            if (d == 0)
                return false;
            if (n % d != 0)
                return false;
            temp = temp / 10;
        }
        return true;
    }

    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> list = new ArrayList<>();
        for (int i = left; i <= right; i++) {
            if (fn(i))
                list.add(i);
        }
        return list;
    }
}