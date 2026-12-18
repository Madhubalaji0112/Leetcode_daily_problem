class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] preNums = new long[n + 1];
        long[] preCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            preNums[i + 1] = preNums[i] + nums[i];
            preCost[i + 1] = preCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        dp[n] = 0; // Base case: no cost to partition an empty suffix

        for (int l = n - 1; l >= 0; l--) {
            dp[l] = Long.MAX_VALUE;
            long remainingCost = preCost[n] - preCost[l];

            for (int r = l; r < n; r++) {
                long subCost = preCost[r + 1] - preCost[l];
                long currentCost = preNums[r + 1] * subCost + (long) k * remainingCost;
                dp[l] = Math.min(dp[l], currentCost + dp[r + 1]);
            }
        }

        return dp[0];
    }
}