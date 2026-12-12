class Solution {
     public int dfs(int i,int j,int m,int n,int[][]dp,int[][] obstacleGrid){
        if(i>=m ||j>=n)return 0;
        if( obstacleGrid[i][j]==1)return 0;
        if(i==m-1 && j==n-1)return 1;
        
        if(dp[i][j]!=-1)return dp[i][j];
        int f1=dfs(i+1,j,m,n,dp,obstacleGrid);
        int f2=dfs(i,j+1,m,n,dp,obstacleGrid);
        return dp[i][j]=f1+f2;
    }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m=obstacleGrid.length;
        int n=obstacleGrid[0].length;
        int[][]dp=new int[m+1][n+1];
        for(int[]rows:dp){
        Arrays.fill(rows,-1);}
        if(obstacleGrid[0][0] == 1 ||
           obstacleGrid[m - 1][n - 1] == 1)
            return 0;
        return dfs(0,0,m,n,dp,obstacleGrid);
    }
}