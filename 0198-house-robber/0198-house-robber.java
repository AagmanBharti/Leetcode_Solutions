class Solution {
    private int func(int idx, int n, int[] nums, int[] dp){
        if(idx >= n) return 0;
        if(dp[idx] != -1) return dp[idx];

        int take = nums[idx] + func(idx + 2, n, nums, dp);
        int notTake = func(idx + 1, n, nums, dp);
        return dp[idx] = Math.max(take, notTake);
    }

    public int rob(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n+1];
        for(int i = 0;i < n+1;i++){
            dp[i] = -1;
        }

        return func(0, n, nums, dp);
    }
}