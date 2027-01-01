class Solution {
    public int mySqrt(int x) {
        int l=0;
        int r=x;
        int ans=0;
        while(l<=r){
            int m=l + (r - l) / 2;
            long sq=(long)m*m;
            if(sq==x){
                return m;
            }else if(sq<x){
                ans=m;
                l=m+1;
            }else{
                r=m-1;
            }
        }
        return ans;
    }
}