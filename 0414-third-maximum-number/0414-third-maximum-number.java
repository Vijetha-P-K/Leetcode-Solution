class Solution {
    public int thirdMax(int[] nums) {
        Integer fm = null;  // first max
        Integer sm = null;  // second max
        Integer tm = null;  // third max
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            // Skip if this number is already one of the max values
            if ((fm != null && num == fm) || (sm != null && num == sm) || (tm != null && num == tm)) {
                continue;
            }
            if (fm == null || num > fm) {
                tm = sm;
                sm = fm;
                fm = num;
            } else if (sm == null || num > sm) {
                tm = sm;
                sm = num;
            } else if (tm == null || num > tm) {
                tm = num;
            }
        }
        // Return third max if it exists, otherwise return the maximum
        return (tm == null) ? fm : tm;
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] nums1 = {3, 2, 1};
        int[] nums2 = {1, 2};
        int[] nums3 = {2, 2, 3, 1};
        
        System.out.println(s.thirdMax(nums1)); // Output: 1
        System.out.println(s.thirdMax(nums2)); // Output: 2
        System.out.println(s.thirdMax(nums3)); // Output: 1
    }
}
