class Solution {
    private final int offset=1000;
    public int dfs(int i,int target,int[]nums,int[][]dp){
        if(target==0 && i==nums.length)return 1;
        if(i>=nums.length)return 0;
        
        int t=target+offset;
        if(t>2000 || t<0) return 0;
        if(dp[i][t]!=-1)return dp[i][t];
        int plus=dfs(i+1,target+nums[i],nums,dp);
        int minus=dfs(i+1,target-nums[i],nums,dp);
        return dp[i][t]=plus+minus;
    }
    public int findTargetSumWays(int[] nums, int target) {
        int[][]dp=new int[nums.length+1][2001];
        for(int[]rows:dp){
            Arrays.fill(rows,-1);
        }
        return dfs(0,target,nums,dp);
    }
}