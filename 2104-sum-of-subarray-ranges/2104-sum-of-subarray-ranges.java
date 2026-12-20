import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sumMax = 0;
        long sumMin = 0;

        Deque<Integer> stack = new ArrayDeque<>();

        // Sum of all subarray minimums
        for (int i = 0; i <= n; i++) {
            long curr = (i == n) ? Long.MIN_VALUE : nums[i];
            while (!stack.isEmpty() && nums[stack.peek()] >= curr) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                long count = (long) (mid - left) * (i - mid);
                sumMin += (long) nums[mid] * count;
            }
            stack.push(i);
        }

        stack.clear();

        // Sum of all subarray maximums
        for (int i = 0; i <= n; i++) {
            long curr = (i == n) ? Long.MAX_VALUE : nums[i];
            while (!stack.isEmpty() && nums[stack.peek()] <= curr) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                long count = (long) (mid - left) * (i - mid);
                sumMax += (long) nums[mid] * count;
            }
            stack.push(i);
        }

        return sumMax - sumMin;
    }
}