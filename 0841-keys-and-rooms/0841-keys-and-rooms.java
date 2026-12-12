class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> adj) {
        int V = adj.size();
        boolean[] visited = new boolean[V];
        ArrayList<Integer> res = new ArrayList<>();

        int src = 0;
        Queue<Integer> q = new LinkedList<>();
        visited[src] = true;
        q.add(src);

        while (!q.isEmpty()) {
            int curr = q.poll();
            res.add(curr);

            for (int i = 0; i < adj.get(curr).size(); i++) {
                int x = adj.get(curr).get(i);
                if (!visited[x]) {
                    visited[x] = true;
                    q.add(x);
                }
            }

        }
        for (int i = 0; i < visited.length; i++) {
            if (!visited[i])
                return false;
        }
        return true;
    }
}