class Solution {
    public Boolean dfs(int i,int sum,int[]nums,Boolean[][]dp){
        if(sum==0)return true;
        if(sum<0||i==nums.length-1)return false;
        if(dp[i][sum]!=null)return dp[i][sum];
        Boolean pick=dfs(i+1,sum-nums[i],nums,dp);
        Boolean notpick=dfs(i+1,sum,nums,dp);
        return dp[i][sum]=pick||notpick;

    }
    public boolean canPartition(int[] nums) {
      int sum=0;
      for(int i:nums){
        sum+=i;
      } 
      if(sum%2!=0)return false;
      Boolean[][]dp=new Boolean[nums.length+1][(sum/2)+1];
      return dfs(0,sum/2,nums,dp);

    }
}