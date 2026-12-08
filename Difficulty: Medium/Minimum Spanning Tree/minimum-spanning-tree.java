import java.util.*;

class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int v = adj.size();
        boolean[] visited = new boolean[v];

        // Each entry is int[]{weight, vertex}
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));

        pq.offer(new int[]{0, 0});
        int mstWeight = 0;
        int visitedCount = 0;

        while (!pq.isEmpty() && visitedCount < v) {
            int[] curr = pq.poll();
            int weight = curr[0];
            int node = curr[1];

            if (visited[node]) {
                continue;
            }

            visited[node] = true;
            mstWeight += weight;
            visitedCount++;

            for (ArrayList<Integer> edge : adj.get(node)) {
                int nextNode = edge.get(0);
                int edgeWeight = edge.get(1);

                if (!visited[nextNode]) {
                    pq.offer(new int[]{edgeWeight, nextNode});
                }
            }
        }

        return mstWeight;
    }
}