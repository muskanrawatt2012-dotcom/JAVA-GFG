import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;

class Solution {
    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        boolean[] visited = new boolean[V];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                dfsOrder(i, adj, visited, stack);
            }
        }

        ArrayList<ArrayList<Integer>> revAdj = new ArrayList<>(V);
        for (int i = 0; i < V; i++) {
            revAdj.add(new ArrayList<>());
        }
        for (int u = 0; u < V; u++) {
            for (int v : adj.get(u)) {
                revAdj.get(v).add(u);
            }
        }

        visited = new boolean[V];
        int sccCount = 0;

        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (!visited[node]) {
                sccCount++;
                dfsTranspose(node, revAdj, visited);
            }
        }

        return sccCount;
    }

    private void dfsOrder(int u, ArrayList<ArrayList<Integer>> adj, boolean[] visited, Deque<Integer> stack) {
        visited[u] = true;
        for (int v : adj.get(u)) {
            if (!visited[v]) {
                dfsOrder(v, adj, visited, stack);
            }
        }
        stack.push(u);
    }

    private void dfsTranspose(int u, ArrayList<ArrayList<Integer>> revAdj, boolean[] visited) {
        visited[u] = true;
        for (int v : revAdj.get(u)) {
            if (!visited[v]) {
                dfsTranspose(v, revAdj, visited);
            }
        }
    }
}