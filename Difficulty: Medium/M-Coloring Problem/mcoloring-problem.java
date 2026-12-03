class Solution {
    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        int v = adj.size();
        int[] colors = new int[v];
        return solve(0, adj, colors, m, v);
    }

    private boolean solve(int node, ArrayList<ArrayList<Integer>> adj, int[] colors, int m, int v) {
        if (node == v) {
            return true;
        }

        for (int c = 1; c <= m; c++) {
            if (isSafe(node, adj, colors, c)) {
                colors[node] = c;
                if (solve(node + 1, adj, colors, m, v)) {
                    return true;
                }
                colors[node] = 0;
            }
        }

        return false;
    }

    private boolean isSafe(int node, ArrayList<ArrayList<Integer>> adj, int[] colors, int col) {
        for (int neighbor : adj.get(node)) {
            if (colors[neighbor] == col) {
                return false;
            }
        }
        return true;
    }
}