class Solution {
    public int dfs(int i,int j,String s1,String s2,int[][]dp){
        int m=s1.length();
        int n=s2.length();
    
        if(i==m) return n-j;
        if(j==n) return m-i;
        if(dp[i][j]!=-1)return dp[i][j];
        if(s1.charAt(i)==s2.charAt(j)) return dp[i][j] = dfs(i+1, j+1, s1, s2, dp);
       int delete  = dfs(i + 1, j, s1, s2, dp);
    int insert  = dfs(i, j + 1, s1, s2, dp);
    int replace = dfs(i + 1, j + 1, s1, s2, dp);

    return dp[i][j] = 1 + Math.min(delete, Math.min(insert, replace));
    }
    public int minDistance(String word1, String word2) {
        int m=word1.length();
        int n=word2.length();
        int[][]dp=new int[m+1][n+1];
        for(int[]rows:dp){
            Arrays.fill(rows,-1);
        }
        return dfs(0,0,word1,word2,dp);
    }
}