class Solution {
    int reachableRooms(int n, int gates[][]) {
        List<List<Integer>> adj = new ArrayList<>();
        List<List<Integer>> revAdj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
            revAdj.add(new ArrayList<>());
        }

        for (int[] gate : gates) {
            adj.get(gate[0]).add(gate[1]);
            revAdj.get(gate[1]).add(gate[0]);
        }

        boolean[] visited = new boolean[n + 1];
        Stack<Integer> stack = new Stack<>();
        for (int i = 1; i <= n; i++) {
            if (!visited[i]) {
                dfs1(i, adj, visited, stack);
            }
        }

        int[] sccId = new int[n + 1];
        List<Integer> sccSizes = new ArrayList<>();
        int sccCount = 0;
        Arrays.fill(visited, false);

        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (!visited[node]) {
                int size = dfs2(node, revAdj, visited, sccId, sccCount);
                sccSizes.add(size);
                sccCount++;
            }
        }

        int[] outDegree = new int[sccCount];
        for (int u = 1; u <= n; u++) {
            for (int v : adj.get(u)) {
                if (sccId[u] != sccId[v]) {
                    outDegree[sccId[u]]++;
                }
            }
        }

        int sinkCount = 0;
        int answer = 0;
        for (int i = 0; i < sccCount; i++) {
            if (outDegree[i] == 0) {
                sinkCount++;
                answer = sccSizes.get(i);
            }
        }

        return sinkCount == 1 ? answer : 0;
    }

    private void dfs1(int u, List<List<Integer>> adj, boolean[] visited, Stack<Integer> stack) {
        visited[u] = true;
        for (int v : adj.get(u)) {
            if (!visited[v]) {
                dfs1(v, adj, visited, stack);
            }
        }
        stack.push(u);
    }

    private int dfs2(int u, List<List<Integer>> revAdj, boolean[] visited, int[] sccId, int id) {
        visited[u] = true;
        sccId[u] = id;
        int size = 1;
        for (int v : revAdj.get(u)) {
            if (!visited[v]) {
                size += dfs2(v, revAdj, visited, sccId, id);
            }
        }
        return size;
    }
}