class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        int[] diff = new int[n + 1];

        for (int[] interval : intervals) {
            int l = interval[0];
            int r = interval[1];
            int count = interval[2];

            diff[l] += count;
            if (r + 1 < n) {
                diff[r + 1] -= count;
            }
        }

        int[] result = new int[n];
        int current = 0;
        for (int i = 0; i < n; i++) {
            current += diff[i];
            result[i] = current;
        }

        return result;
    }
}