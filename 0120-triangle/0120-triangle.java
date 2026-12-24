class Solution {
    public static int fn(List<List<Integer>> triangle, int i, int j, int[][] dp) {
        int rows = triangle.size();
        if (i == rows - 1) {
            return triangle.get(i).get(j);
        }
        if (dp[i][j] != Integer.MIN_VALUE) {
            return dp[i][j];
        }
        int down = triangle.get(i).get(j) + fn(triangle, i + 1, j, dp);
        int dia = triangle.get(i).get(j) + fn(triangle, i + 1, j + 1, dp);
        return dp[i][j] = Math.min(down, dia);
    }

    public int minimumTotal(List<List<Integer>> triangle) {
        int[][] dp = new int[200][200];
        for (int[] rows : dp) {
            Arrays.fill(rows, Integer.MIN_VALUE);
        }
        return fn(triangle, 0, 0, dp);
    }
}

// public static int listmin(List<Integer> list) {
//     Collections.sort(list);
//     return list.get(0);
// }

// public int minimumTotal(List<List<Integer>> triangle) {
// int sum = 0;
// for (int i = 0; i < triangle.size(); i++) {
//     sum += listmin(triangle.get(i));
// }
// return sum;