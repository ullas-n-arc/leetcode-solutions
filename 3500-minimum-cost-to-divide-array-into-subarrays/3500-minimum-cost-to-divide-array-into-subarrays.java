class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] dp = new long[n + 1];
        Arrays.fill(dp, -1);

        long[] preNum = new long[n + 1];
        long[] preCost = new long[n + 1];

        for(int i = 0; i < n; i++){
            preNum[i + 1] = preNum[i] + nums[i];
            preCost[i + 1] = preCost[i] + cost[i];
        }

        return solve(0, nums, k, preNum, preCost, dp);
    }

    private long solve(int i, int[] nums, int k, long[] preNum, long[] preCost, long[] dp) {
        int n = nums.length;

        if(i == n){
            return 0;
        }

        if(dp[i] != -1){
            return dp[i];
        }

        long ans = Long.MAX_VALUE;

        for(int j = i; j < n; j++){

            long sumNum = preNum[j + 1];
            long sumCost = preCost[j + 1] - preCost[i];
            long remCost = preCost[n] - preCost[i];
            long currCost = sumNum * sumCost+ (long) k * remCost;

            currCost += solve(j + 1, nums, k, preNum, preCost, dp);

            ans = Math.min(ans, currCost);
        }

        return dp[i] = ans;
    }
}