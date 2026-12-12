class Solution {
    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        ArrayList<Integer> res = new ArrayList<>();

        if (V == 1) {
            res.add(0);
            return res;
        }

        int[] degree = new int[V];
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < V; i++) {
            degree[i] = adj.get(i).size();
            if (degree[i] == 1) {
                q.add(i);
            }
        }

        int remaining = V;
        while (remaining > 2) {
            int size = q.size();
            remaining -= size;

            for (int i = 0; i < size; i++) {
                int curr = q.poll();
                for (int neighbor : adj.get(curr)) {
                    degree[neighbor]--;
                    if (degree[neighbor] == 1) {
                        q.add(neighbor);
                    }
                }
            }
        }

        while (!q.isEmpty()) {
            res.add(q.poll());
        }

        return res;
    }
}