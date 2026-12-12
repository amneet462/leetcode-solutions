class Solution {
    public int dfs(int i,int j,int m,int n,int[][]dp){
        if(i==m-1 || j==n-1)return 1;
        if(dp[i][j]!=-1)return dp[i][j];
        int f1=dfs(i+1,j,m,n,dp);
        int f2=dfs(i,j+1,m,n,dp);
        return dp[i][j]=f1+f2;
    }
    public int uniquePaths(int m, int n) {
        int[][]dp=new int[m+1][n+1];
        for(int[]rows:dp){
        Arrays.fill(rows,-1);}
        return dfs(0,0,m,n,dp);
    }
}