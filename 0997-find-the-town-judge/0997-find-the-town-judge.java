class Solution {
    public int findJudge(int n, int[][] trust) {
        int[][] adj = new int[n + 1][n + 1];
        for (int i = 0; i < trust.length; i++) {
            int u = trust[i][0];
            int v = trust[i][1];
            adj[u][v] = 1;
        }
        int in = 0;
        int out = 0;
        for (int i = 1; i <= n; i++) {
            in = 0;
            out = 0;
            for (int j = 1; j <= n; j++) {
                if (adj[i][j] == 1)
                    out++;
                if (adj[j][i] == 1)
                    in++;
            }
            if (in == n - 1 && out == 0)
                return i;

        }
        return -1;
    }
}