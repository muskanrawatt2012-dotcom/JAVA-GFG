class Solution {
    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        int[] firstBfs = bfs(0, adj);
        int[] secondBfs = bfs(firstBfs[0], adj);
        return secondBfs[1];
    }

    private int[] bfs(int start, ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();

        queue.offer(start);
        visited[start] = true;

        int farthestNode = start;
        int distance = -1;

        while (!queue.isEmpty()) {
            int size = queue.size();
            distance++;
            for (int i = 0; i < size; i++) {
                int curr = queue.poll();
                farthestNode = curr;

                for (int neighbor : adj.get(curr)) {
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.offer(neighbor);
                    }
                }
            }
        }

        return new int[]{farthestNode, distance};
    }
}