class Solution {
    public int dfs(int i,int j,int m,List<List<Integer>> triangle,int[][]dp){

        if(i==m-1)return triangle.get(i).get(j);
        if(dp[i][j]!=-Integer.MIN_VALUE)return dp[i][j];
        int p=dfs(i+1,j,m,triangle,dp)+triangle.get(i).get(j);
        int q=dfs(i+1,j+1,m,triangle,dp)+triangle.get(i).get(j);
        return dp[i][j]=Math.min(p,q);
    }
    public int minimumTotal(List<List<Integer>> triangle) {
        int m=triangle.size();
        int[][]dp=new int[m+1][m+1];
        for(int[]rows:dp){
            Arrays.fill(rows,-Integer.MIN_VALUE);
        }
        return dfs(0,0,m,triangle,dp);
    }
}