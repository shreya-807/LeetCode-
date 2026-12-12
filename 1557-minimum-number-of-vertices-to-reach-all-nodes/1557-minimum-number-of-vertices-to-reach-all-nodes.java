class Solution {
    public List<Integer> findSmallestSetOfVertices(int n, List<List<Integer>> edges) {
        // int[][] adj = new int[n][n];
        // for (int i = 0; i < edges.size(); i++) {
        //     int u = edges.get(i).get(0);
        //     int v = edges.get(i).get(1);
        //     adj[u][v] = 1;

        // }
        // int[] indegree = new int[n];
        // for (int j = 0; j < adj.length; j++) {
        //     int sum = 0;
        //     for (int i = 0; i < adj[j].length; i++) {
        //         sum += adj[i][j];
        //     }
        //     indegree[j] = sum;
        // }
        // List<Integer> res = new ArrayList<>();
        // for (int i = 0; i < indegree.length; i++) {
        //     if (indegree[i] == 0)
        //         res.add(i);
        // }
        // return res;
        int[] indegree = new int[n];
        for (int i = 0; i < edges.size(); i++) {
            int u = edges.get(i).get(1);
            indegree[u]++;
        }
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0)
                res.add(i);

        }
        return res;

    }
}