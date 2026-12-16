class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] pref = new int[n];
        int[] suff = new int[n];

        pref[0] = 1;
        int ans = 1;
        for (int i = 1; i < n; i++) {
            pref[i] = (nums[i - 1] <= nums[i]) ? pref[i - 1] + 1 : 1;
            ans = Math.max(ans, pref[i]);
        }

        suff[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            suff[i] = (nums[i] <= nums[i + 1]) ? suff[i + 1] + 1 : 1;
            ans = Math.max(ans, suff[i]);
        }

        for (int i = 0; i < n; i++) {
            int left = (i > 0) ? pref[i - 1] : 0;
            int right = (i + 1 < n) ? suff[i + 1] : 0;

            // 1. Extend only left, or 2. Extend only right
            ans = Math.max(ans, Math.max(left + 1, right + 1));

            // 3. Bridge both left and right if valid
            if (i == 0 || i == n - 1 || nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, left + right + 1);
            }
        }

        return ans;
    }
}