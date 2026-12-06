class Solution {
    public int helper(int idx,int n,String s,int[]dp){
        if(idx==n)return 1;
       
        if(s.charAt(idx)=='0')return 0;
        if(dp[idx]!=-1)return dp[idx];
       // dp[0]=0;
        int onedigit=helper(idx+1,n,s,dp);
        int secdigit=0;
        if(idx+1<n){
            int num=(s.charAt(idx)-'0')*10+(s.charAt(idx+1)-'0');
            if(num>=10 && num<=26){
                secdigit=helper(idx+2,n,s,dp);
            }
        }
        return dp[idx]=onedigit+secdigit;
    }
    public int numDecodings(String s) {
        int n=s.length();
        int dp[]=new int[n+1];
        Arrays.fill(dp,-1);
        return helper(0,n,s,dp);
    }
}