class Solution {
    public int minimumCost(int[] cost) {
        int curr = 0;
        int n = cost.length;
        Arrays.sort(cost);
        for(int i=n-1;i>=0;i-=3)
        {
            curr+=cost[i];
            if(i-1 >= 0)
            {
                curr += cost[i-1];
            }
        }
        return curr;
    }
}