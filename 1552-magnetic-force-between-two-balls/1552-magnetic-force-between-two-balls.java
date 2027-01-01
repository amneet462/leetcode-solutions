class Solution {
     public boolean ispossible(int m,int k,int[]arr){
        int cows=1;
        int dist=arr[0];
        for(int i=0;i<arr.length;i++){
            if((arr[i]-dist)>=m){
                cows++;
                dist=arr[i];
            }
        }
        if(cows>=k)return true;
        return false;
    }
    public int maxDistance(int[] position, int m) {
       Arrays.sort(position);
        int l=1;
         int min=Integer.MAX_VALUE;
        int max=0;
        for(int i=0;i<position.length;i++){
            min=Math.min(min,position[i]);
            max=Math.max(max,position[i]);
        }
        int r=max-min;
        int ans=0;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(ispossible(mid,m,position)){
                ans=mid;
                l=mid+1;
            }else{
               r=mid-1;
            }
        }
        return ans;  
    }
}

