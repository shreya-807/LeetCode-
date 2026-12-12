class Solution {
    public int maximalNetworkRank(int n, int[][] roads) {
        int[][] adj = new int[n][n];
        for (int i = 0; i < roads.length; i++) {
            int u = roads[i][0];
            int v = roads[i][1];
            adj[u][v] = 1;
            adj[v][u] = 1;
        }
        int[] degree = new int[n];
        for (int i = 0; i < adj.length; i++) {
            int sum = 0;
            for (int j = 0; j < adj[i].length; j++) {
                sum += adj[i][j];
            }
            degree[i] = sum;
        }
        int ans = Integer.MIN_VALUE;
        for (int i = 0; i < degree.length; i++) {
            for (int j = i + 1; j < degree.length; j++) {
                int cal = degree[i] + degree[j];
                if (adj[i][j] == 1)
                    cal--;
                ans = Math.max(ans, cal);

            }
        }
        return ans;
    }
}