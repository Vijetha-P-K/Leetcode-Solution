import java.util.*;

class Solution {
    public int minSelection(int[][] availableIntervals, int[][] targetIntervals) {
        // 1. Merge target intervals
        Arrays.sort(targetIntervals, (a, b) -> a[0] - b[0]);
        List<int[]> merged = new ArrayList<>();
        for (int[] t : targetIntervals) {
            if (!merged.isEmpty() && t[0] <= merged.get(merged.size() - 1)[1]) {
                int[] last = merged.get(merged.size() - 1);
                last[1] = Math.max(last[1], t[1]);
            } else {
                merged.add(new int[]{t[0], t[1]});
            }
        }

        // 2. Sort available by start
        Arrays.sort(availableIntervals, (a, b) -> a[0] - b[0]);
        int n = availableIntervals.length;

        int idx = 0, best = 0, cur = 0, count = 0;

        // 3. Greedy cover
        for (int[] seg : merged) {
            int L = seg[0], R = seg[1];
            while (cur < R) {
                int need = (cur >= L) ? cur : L;

                while (idx < n && availableIntervals[idx][0] <= need) {
                    best = Math.max(best, availableIntervals[idx][1]);
                    idx++;
                }

                if (cur >= L ? best <= cur : best < L) {
                    return -1;
                }

                cur = best;
                count++;
            }
        }
        return count;
    }
}