class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] visTime = new int[n];
        int time = 1;
        int maxLen = -1;

        for (int i = 0; i < n; i++) {
            if (visTime[i] != 0) continue;

            int startTime = time;
            int curr = i;

            while (curr != -1 && visTime[curr] == 0) {
                visTime[curr] = time++;
                curr = adj.get(curr).isEmpty() ? -1 : adj.get(curr).get(0);
            }

            if (curr != -1 && visTime[curr] >= startTime) {
                maxLen = Math.max(maxLen, time - visTime[curr]);
            }
        }

        return maxLen;
    }
}