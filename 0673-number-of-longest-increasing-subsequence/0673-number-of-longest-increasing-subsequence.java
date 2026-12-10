class Solution {
    public int findNumberOfLIS(int[] nums) {
        int n=nums.length;
        int max=0;
        int count=0;
        int[]dp=new int[n];
       int[]res=new int[n];
        Arrays.fill(dp,1);
        Arrays.fill(res,1);
        
        for(int i=0;i<n;i++){
            for(int j=0;j<i;j++){
                if(nums[j]<nums[i]){
                    if(dp[j]+1>dp[i]){
                    dp[i]=Math.max(dp[i],dp[j]+1);
                    res[i]=res[j];
                    }
                else if(dp[j]+1==dp[i]){
                    res[i]+=res[j];
                }
                }
            }
        }
        
        for(int i=0;i<n;i++){
            if(dp[i]>max){
                max=dp[i];
            }
        }
        int ans=0;
        for(int i=0;i<n;i++){
            if(dp[i]==max){
                ans+=res[i];
            }
        }
        
        
        return ans;
    }
}