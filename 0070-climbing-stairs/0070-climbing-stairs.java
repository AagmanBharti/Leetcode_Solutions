class Solution {
    private int ways(int idx, int n, int[] dp){
        if(idx > n) return 0;
        if(idx == n) return 1;
        if(dp[idx] != -1) return dp[idx];
        return dp[idx] = ways(idx + 1, n, dp) + ways(idx + 2, n, dp);
    }
    
    public int climbStairs(int n) {
        int[] dp = new int[n+1];
        for(int i = 0;i < dp.length;i++) dp[i] = -1;
        return ways(0, n, dp);
    }
}