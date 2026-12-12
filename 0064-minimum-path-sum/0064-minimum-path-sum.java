class Solution {
     public int dfs(int i,int j,int m,int n,int[][]dp,int[][]grid){
        if(i>=m || j>=n)return (int)1e9;
        if(i == m-1 && j == n-1)
    return grid[i][j];
        if(dp[i][j]!=-1)return dp[i][j];
        int f1=dfs(i+1,j,m,n,dp,grid)+grid[i][j];
        int f2=dfs(i,j+1,m,n,dp,grid)+grid[i][j];
        return dp[i][j]=Math.min(f1,f2);
    }
   
    public int minPathSum(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int[][]dp=new int[m+1][n+1];
        for(int[]rows:dp){
        Arrays.fill(rows,-1);}
        return dfs(0,0,m,n,dp,grid);
    }
}