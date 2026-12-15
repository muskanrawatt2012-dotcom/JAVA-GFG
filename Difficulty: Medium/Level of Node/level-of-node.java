class Solution {
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        int n = adj.size();
        if (x < 0 || x >= n) return -1;
        boolean[] visited = new boolean[n];
        java.util.Queue<Integer> q = new java.util.LinkedList<>();
        q.offer(0);
        visited[0] = true;
        int level = 0;
        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int node = q.poll();
                if (node == x) return level;
                for (int nb : adj.get(node)) {
                    if (!visited[nb]) {
                        visited[nb] = true;
                        q.offer(nb);
                    }
                }
            }
            level++;
        }
        return -1;
    }
}