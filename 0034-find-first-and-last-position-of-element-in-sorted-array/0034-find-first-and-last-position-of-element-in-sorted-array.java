class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first=binarysearch(nums,target,true);
        int last=binarysearch(nums,target,false);
        return new int[]{first,last};
    }
    public int binarysearch(int[]nums,int target, boolean isfind){
        int l=0;
        int h=nums.length-1;
        int res=-1;
        while(l<=h){
            int m=l+(h-l)/2;
            if(nums[m]==target){
                res=m;
                if(isfind){
                    h=m-1;
                }else{
                    l=m+1;
                }
            }else if(nums[m]<target){
                l=m+1;
            }else{
                h=m-1;
            }
        }
        return res;
    }
}