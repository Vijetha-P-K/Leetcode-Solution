class Solution {
    public long maxProduct(int[] nums) {
        long abs1 = 0, abs2 = 0;

        for (int num : nums) {
            long val = Math.abs((long) num);
            if (val >= abs1) {
                abs2 = abs1;
                abs1 = val;
            } else if (val > abs2) {
                abs2 = val;
            }
        }

        return abs1 * abs2 * 100_000L;
    }
}