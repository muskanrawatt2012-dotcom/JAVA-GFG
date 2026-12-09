class Solution {
    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int V = adj.size();
        int minCycle = Integer.MAX_VALUE;

        for (int u = 0; u < V; u++) {
            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int w = edge.get(1);

                if (u < v) {
                    int dist = dijkstra(V, adj, u, v);
                    if (dist != Integer.MAX_VALUE) {
                        minCycle = Math.min(minCycle, dist + w);
                    }
                }
            }
        }

        return minCycle;
    }

    private int dijkstra(int V, ArrayList<ArrayList<ArrayList<Integer>>> adj, int src, int dest) {
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.add(new int[]{src, 0});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int u = curr[0];
            int d = curr[1];

            if (d > dist[u]) continue;
            if (u == dest) return d;

            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int w = edge.get(1);

                if ((u == src && v == dest) || (u == dest && v == src)) {
                    continue;
                }

                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.add(new int[]{v, dist[v]});
                }
            }
        }

        return dist[dest];
    }
}