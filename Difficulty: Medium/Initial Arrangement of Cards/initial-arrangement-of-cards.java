import java.util.ArrayList;

class Solution {
    int[] left, right, sz, prio;
    int seed = 123456789;

    int nextRand() {
        seed ^= seed << 13;
        seed ^= seed >>> 17;
        seed ^= seed << 5;
        return seed;
    }

    void update(int x) {
        sz[x] = 1 + sz[left[x]] + sz[right[x]];
    }

    int merge(int a, int b) {
        if (a == 0) return b;
        if (b == 0) return a;
        if (prio[a] > prio[b]) {
            right[a] = merge(right[a], b);
            update(a);
            return a;
        } else {
            left[b] = merge(a, left[b]);
            update(b);
            return b;
        }
    }

    void split(int t, int k, int[] res) {
        if (t == 0) {
            res[0] = res[1] = 0;
            return;
        }
        if (sz[left[t]] >= k) {
            split(left[t], k, res);
            left[t] = res[1];
            update(t);
            res[1] = t;
        } else {
            split(right[t], k - sz[left[t]] - 1, res);
            right[t] = res[0];
            update(t);
            res[0] = t;
        }
    }

    public ArrayList<Integer> rotation(int n) {
        left = new int[n + 1];
        right = new int[n + 1];
        sz = new int[n + 1];
        prio = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            sz[i] = 1;
            prio[i] = nextRand();
        }

        int root = n;
        int len = 1;

        for (int k = n - 1; k >= 1; k--) {
            root = merge(k, root);
            len++;
            int r = k % len;
            if (r != 0) {
                int[] res = new int[2];
                split(root, len - r, res);
                root = merge(res[1], res[0]);
            }
        }

        ArrayList<Integer> ans = new ArrayList<>(n);
        int[] stack = new int[n + 1];
        int top = 0;
        int cur = root;

        while (cur != 0 || top > 0) {
            while (cur != 0) {
                stack[top++] = cur;
                cur = left[cur];
            }
            cur = stack[--top];
            ans.add(cur);
            cur = right[cur];
        }

        return ans;
    }
}