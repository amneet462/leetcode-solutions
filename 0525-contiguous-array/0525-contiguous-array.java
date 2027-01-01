class Solution {
    public int findMaxLength(int[] nums) {
      HashMap<Integer,Integer>mp=new HashMap<>();
      for(int i=0;i<nums.length;i++){
        if(nums[i]==0){
            nums[i]=-1;
        }
      } 
      mp.put(0,-1);
      int psum=0;
      int len=0; 
      for(int i=0;i<nums.length;i++){
        psum+=nums[i];
        if(mp.containsKey(psum)){
            len=Math.max(len,i-mp.get(psum));
        }
        mp.putIfAbsent(psum,i);
      } 
      return len;
    }
}