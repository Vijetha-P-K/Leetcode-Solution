class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        // left[i]: length of longest arithmetic subarray ending at index i
        int[] left = new int[n];
        left[0] = 1;
        left[1] = 2;
        for (int i = 2; i < n; i++) {
            if ((long) nums[i] - nums[i - 1] == (long) nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        // right[i]: length of longest arithmetic subarray starting at index i
        int[] right = new int[n];
        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if ((long) nums[i + 1] - nums[i] == (long) nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int ans = 2;
        for (int i = 0; i < n; i++) {
            // Keep existing subarrays without modifying index i
            ans = Math.max(ans, left[i]);
            ans = Math.max(ans, right[i]);

            // Replace nums[i] to extend the left subarray by 1
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }

            // Replace nums[i] to extend the right subarray by 1
            if (i + 1 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            // Replace nums[i] to bridge left and right subarrays
            if (i > 0 && i + 1 < n) {
                long diff = (long) nums[i + 1] - nums[i - 1];
                if (diff % 2 == 0) {
                    long targetDiff = diff / 2;
                    long leftEnd = nums[i - 1];
                    long rightStart = nums[i + 1];

                    // Ensure leftEnd to rightStart is two steps of targetDiff
                    if (leftEnd + 2 * targetDiff == rightStart) {
                        int leftLen = 1;
                        if (i - 1 >= 1 && (long) nums[i - 1] - nums[i - 2] == targetDiff) {
                            leftLen = left[i - 1];
                        }

                        int rightLen = 1;
                        if (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == targetDiff) {
                            rightLen = right[i + 1];
                        }

                        // leftLen elements + replaced nums[i] + rightLen elements
                        ans = Math.max(ans, leftLen + rightLen + 1);
                    }
                }
            }
        }

        return ans;
    }
}