class Solution {
    private int paths(int i, int j, int m, int n, int[][] dp){
        if(i == m && j == n) return 1;
        if(i > m || j > n) return 0;
        if(dp[i][j] != -1) return dp[i][j];

        int rightPaths = paths(i, j+1, m, n, dp);
        int downPaths = paths(i+1, j, m, n, dp);
        return dp[i][j] = rightPaths + downPaths;
    }
    
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m+1][n+1];
        for(int i = 0;i < m+1;i++){
            for(int j = 0;j < n+1;j++){
                dp[i][j] = -1;
            }
        }

        return paths(0, 0, m-1, n-1, dp);
    }
}