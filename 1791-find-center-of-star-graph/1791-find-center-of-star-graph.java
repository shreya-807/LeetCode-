class Solution {
    public int findCenter(int[][] edges) {
        // // // matrix
        // // int n = edges.length + 1;
        // // int[][] adj = new int[edges.length+2][edges.length+2];

        // // for (int i = 0; i < edges.length; i++) {
        // //     int u = edges[i][0];
        // //     int v = edges[i][1];
        // //     adj[u][v] = 1;
        // //     adj[v][u] = 1;
        // // }
        // // int count = 0;
        // // for (int i = 1; i <= n; i++) {
        // //     count=0;
        // //     for (int j = 1; j <= n; j++) {
        // //         if (adj[i][j] == 1)
        // //             count++;
        // //         if (count == n - 1)
        // //             return i;
        // //     }
        // // }
        // // return 0;

        // int u = edges[0][0];
        // int v = edges[0][1];
        // int count = 0;

        // for (int i = 1; i < edges.length; i++) {
        //     if (u == edges[i][0] || u == edges[i][1])
        //         count++;
        //     if (count == edges.length - 1)
        //         return u;
        // }

        // count = 0;
        // for (int i = 1; i < edges.length; i++) {
        //     if (v == edges[i][0] || v == edges[i][1])
        //         count++;
        //     if (count == edges.length - 1)
        //         return v;
        // }
        // return 0;

        // int u= edges[0][0];
        // int v= edges[0][1];
        //  int uu= edges[1][0];
        //  int vv=edges[1][1];

        if (edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1])
            return edges[0][0];
        else
            return edges[0][1];

    }
}