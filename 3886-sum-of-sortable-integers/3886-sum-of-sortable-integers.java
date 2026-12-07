import java.util.Arrays;

class Solution {
    public int sortableIntegers(int[] nums) {
        int n = nums.length;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);

        int totalSum = 0;

        for (int k = 1; k <= n; k++) {
            if (n % k != 0) {
                continue;
            }
            if (isSortable(nums, sorted, n, k)) {
                totalSum += k;
            }
        }

        return totalSum;
    }

    private boolean isSortable(int[] nums, int[] sorted, int n, int k) {
        for (int start = 0; start < n; start += k) {
            int blockMin = sorted[start];
            int blockMax = sorted[start + k - 1];
            int drops = 0;

            for (int offset = 0; offset < k; offset++) {
                int curr = nums[start + offset];
                int next = nums[start + ((offset + 1) % k)];

                if (curr < blockMin || curr > blockMax) {
                    return false;
                }
                if (curr > next) {
                    drops++;
                    if (drops > 1) {
                        return false;
                    }
                }
            }

            // Ensure frequencies in this block match sorted[start .. start + k - 1]
            int[] blockCopy = Arrays.copyOfRange(nums, start, start + k);
            Arrays.sort(blockCopy);
            for (int offset = 0; offset < k; offset++) {
                if (blockCopy[offset] != sorted[start + offset]) {
                    return false;
                }
            }
        }
        return true;
    }
}