class Solution {
    public int dfs(int i,int buy,int[] prices, int fee,int[][]dp){
        if(i>=prices.length)return 0;
        if(dp[i][buy]!=-1)return dp[i][buy];
        int profit=0;
        if(buy==1){
            int take=dfs(i+1,0,prices,fee,dp)-prices[i];
            int nottake=dfs(i+1,1,prices,fee,dp);
            profit=Math.max(take,nottake);
        }
        else if(buy==0){
            int sell=dfs(i+1,1,prices,fee,dp)+prices[i]-fee;
            int notsell=dfs(i+1,0,prices,fee,dp);
            profit = Math.max(sell, notsell);
        }
        
        return dp[i][buy]=profit;
    }
    public int maxProfit(int[] prices, int fee) {
        int[][]dp=new int[prices.length][2];
        for(int[]rows:dp){
            Arrays.fill(rows,-1);
        }
        return dfs(0,1,prices,fee,dp);
    }
}