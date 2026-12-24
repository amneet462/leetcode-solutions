class Solution {
    public int arrayPairSum(int[] nums) {
       Arrays.sort(nums);
       int n=nums.length;
        int sum=0;
        int i=0;
        int j=1;
        while(j<n){
            sum+=Math.min(nums[i],nums[j]);
            i+=2;j+=2;
        }
        return sum;
    }
}