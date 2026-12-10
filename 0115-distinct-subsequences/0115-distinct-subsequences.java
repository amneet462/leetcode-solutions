class Solution {
    public int dfs(int i,int j,String s,String t,int[][]dp){
        int m=s.length();
        int n=t.length();
        if(j==t.length())return 1;
        if(i==s.length())return 0;
        if(dp[i][j]!=-1)return dp[i][j];
        int pick=0;
        if(s.charAt(i)==t.charAt(j)){
          pick=dfs(i+1,j+1,s,t,dp);
        }
        int notpick=dfs(i+1,j,s,t,dp);
        return dp[i][j]=pick+notpick;
    }
    public int numDistinct(String s, String t) {
        int m=s.length();
        int n=t.length();
        int[][]dp=new int[m+1][n+1];
        for(int[]rows:dp){
            Arrays.fill(rows,-1);
        }
        return dfs(0,0,s,t,dp);
    }
}