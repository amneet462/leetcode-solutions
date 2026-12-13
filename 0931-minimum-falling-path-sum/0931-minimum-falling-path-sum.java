class Solution {
    public int dfs(int i,int j,int[][]matrix,int[][]dp){
        int m=matrix.length;
        int n=matrix[0].length;
        
        if (j < 0 || j >= n)
            return (int)1e9;
        if(i == m - 1) return matrix[i][j];
        if(dp[i][j]!=-Integer.MIN_VALUE)return dp[i][j];
        int u=Integer.MAX_VALUE;
        if(j-1>=0){
        u=dfs(i+1,j-1,matrix,dp)+matrix[i][j];}
        int d=dfs(i+1,j,matrix,dp)+matrix[i][j];
        int v=dfs(i+1,j+1,matrix,dp)+matrix[i][j];
        return dp[i][j]=Math.min(u,Math.min(d,v));
    }
    public int minFallingPathSum(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        int[][]dp=new int[m+1][n+1];
        for(int[]rows:dp){
            Arrays.fill(rows,-Integer.MIN_VALUE);
        }
        int ans = Integer.MAX_VALUE;

for(int col=0; col<n; col++){
    ans = Math.min(ans, dfs(0,col,matrix,dp));
}

return ans;
    }
}