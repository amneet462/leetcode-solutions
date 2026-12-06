class Solution {
    public int help(int n,int[]dp){
        if(n==0)return 0;
        if(dp[n]!=-1)return dp[n];
        int min=(int)1e9;
        for(int i=1;i*i<=n;i++){
            int sq=i*i;
            min=Math.min(min,1+help(n-sq,dp));
        }
        return dp[n]=min;
    }
    public int numSquares(int n) {
        int[]dp=new int[n+1];
        Arrays.fill(dp,-1);
       return help(n,dp);
     
    }
}