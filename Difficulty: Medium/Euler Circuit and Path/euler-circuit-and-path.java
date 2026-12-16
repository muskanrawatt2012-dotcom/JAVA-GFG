class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size();
        boolean[] visited = new boolean[v];

        int start = -1;
        for (int i = 0; i < v; i++) {
            if (!adj.get(i).isEmpty()) {
                start = i;
                break;
            }
        }

        if (start == -1) {
            return 2;
        }

        dfs(start, adj, visited);

        for (int i = 0; i < v; i++) {
            if (!adj.get(i).isEmpty() && !visited[i]) {
                return 0;
            }
        }

        int oddCount = 0;
        for (int i = 0; i < v; i++) {
            if (adj.get(i).size() % 2 != 0) {
                oddCount++;
            }
        }

        if (oddCount == 0) {
            return 2;
        } else if (oddCount == 2) {
            return 1;
        } else {
            return 0;
        }
    }

    private void dfs(int node, ArrayList<ArrayList<Integer>> adj, boolean[] visited) {
        visited[node] = true;
        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, adj, visited);
            }
        }
    }
}