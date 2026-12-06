class Solution {
    public int helper(int idx,int[]nums, int[] dp){
        int n=nums.length;
        if(idx>=nums.length-1)return 0;
        if(dp[idx]!=-1)return dp[idx];
        int minj=(int)1e9;
        for(int i=1;i<=nums[idx];i++){
            if(i+idx<n){
                minj=Math.min(minj,1+helper(idx+i,nums,dp));
            }
        }
        return dp[idx]=minj;
    }
    public int jump(int[] nums) {
        int n=nums.length;
        int[] dp=new int[n+1];
      Arrays.fill(dp,-1);  
      return helper(0,nums,dp);
    }
}