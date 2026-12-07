class Solution {
    public int sumCounts(int[] nums) {
        int n = nums.length;
        long MOD = 1_000_000_007;
        
        SegmentTree tree = new SegmentTree(n);
        java.util.HashMap<Integer, Integer> lastSeen = new java.util.HashMap<>();
        
        long totalSum = 0;
        
        for (int j = 0; j < n; j++) {
            int x = nums[j];
            int i = lastSeen.getOrDefault(x, -1);
            
            tree.update(1, 0, n - 1, i + 1, j, 1);
            lastSeen.put(x, j);
            
            totalSum = (totalSum + tree.sum[1]) % MOD;
        }
        
        return (int) totalSum;
    }
    
    static class SegmentTree {
        int n;
        long[] sum;   
        long[] linear;   
        long[] lazy;     
        long MOD = 1_000_000_007;
        
        SegmentTree(int n) {
            this.n = n;
            sum = new long[4 * n];
            linear = new long[4 * n];
            lazy = new long[4 * n];
        }
        
        void apply(int node, int l, int r, long val) {
            int len = (r - l + 1);
            // sum_new = sum_old + 2 * val * linear_old + val^2 * len
            sum[node] = (sum[node] + 2 * val * linear[node] % MOD + val * val % MOD * len) % MOD;
            // linear_new = linear_old + val * len
            linear[node] = (linear[node] + val * len) % MOD;
            lazy[node] = (lazy[node] + val) % MOD;
        }
        
        void pushDown(int node, int l, int r) {
            if (lazy[node] != 0) {
                int mid = l + (r - l) / 2;
                apply(2 * node, l, mid, lazy[node]);
                apply(2 * node + 1, mid + 1, r, lazy[node]);
                lazy[node] = 0;
            }
        }
        
        void pushUp(int node) {
            sum[node] = (sum[2 * node] + sum[2 * node + 1]) % MOD;
            linear[node] = (linear[2 * node] + linear[2 * node + 1]) % MOD;
        }
        
        void update(int node, int l, int r, int ql, int qr, long val) {
            if (ql > r || qr < l) return;
            if (ql <= l && r <= qr) {
                apply(node, l, r, val);
                return;
            }
            pushDown(node, l, r);
            int mid = l + (r - l) / 2;
            update(2 * node, l, mid, ql, qr, val);
            update(2 * node + 1, mid + 1, r, ql, qr, val);
            pushUp(node);
        }
    }
}