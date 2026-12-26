import java.util.*;

class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;
        int[][] pairs = new int[n][2];
        for (int i = 0; i < n; i++) {
            pairs[i][0] = arr[i];
            pairs[i][1] = i;
        }

        Arrays.sort(pairs, (a, b) -> Integer.compare(a[0], b[0]));

        int deques = 1;
        boolean decreasing = true;
        int prevIdx = pairs[0][1];

        for (int i = 1; i < n; i++) {
            int currIdx = pairs[i][1];
            if (decreasing) {
                if (currIdx > prevIdx) {
                    decreasing = false;
                }
            } else {
                if (currIdx < prevIdx) {
                    deques++;
                    decreasing = true;
                }
            }
            prevIdx = currIdx;
        }

        return deques;
    }
}