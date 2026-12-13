class Solution {
    public int dfs(int i,int amount,int[]coins,int[][]dp){
        if(amount==0)return 1;
        if(i==coins.length || amount<0)return 0;
        if(dp[i][amount]!=-1)return dp[i][amount];
        int pick=dfs(i,amount-coins[i],coins,dp);
        int notpick=dfs(i+1,amount,coins,dp);
        return dp[i][amount]=pick+notpick;
    }
    public int change(int amount, int[] coins) {
        int[][]dp=new int[coins.length+1][amount+1];
        for(int[]rows:dp){
            Arrays.fill(rows,-1);
        }
        return dfs(0,amount,coins,dp);
    }
}