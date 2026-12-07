class Solution {
    public int minDeletions(int[] nums) {
        int deletions = 0;
        int lastKept = nums[0];
        
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == lastKept) {
                deletions++;
            } else {
                lastKept = nums[i];
            }
        }
        
        return deletions;
    }
}