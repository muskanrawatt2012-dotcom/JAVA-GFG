class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            result.add(new ArrayList<>());
        }

        for (int i = 0; i < V; i++) {
            boolean[] visited = new boolean[V];
            dfs(i, i, adj, visited, result);
        }

        return result;
    }

    private void dfs(int ancestor, int curr, ArrayList<ArrayList<Integer>> adj, 
                     boolean[] visited, ArrayList<ArrayList<Integer>> result) {
        visited[curr] = true;

        for (int neighbor : adj.get(curr)) {
            if (!visited[neighbor]) {
                result.get(neighbor).add(ancestor);
                dfs(ancestor, neighbor, adj, visited, result);
            }
        }
    }
}