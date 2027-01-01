class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        
        int total = 0;

        int maxSum = Integer.MIN_VALUE;
        int minSum = Integer.MAX_VALUE;

        int currMax = 0;
        int currMin = 0;
        for(int i=0;i<nums.length;i++){
            currMax=Math.max(nums[i],currMax+nums[i]);
            maxSum=Math.max(currMax,maxSum);
            currMin=Math.min(nums[i],currMin+nums[i]);
            minSum=Math.min(currMin,minSum);
       total+=nums[i];
        }
        if(maxSum<0){
        return maxSum;}
        return Math.max(maxSum,total-minSum);
    }
}