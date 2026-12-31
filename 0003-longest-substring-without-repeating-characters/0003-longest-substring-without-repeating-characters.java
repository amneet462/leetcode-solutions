class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l=0;
        int maxlen=0;
        HashMap<Character,Integer>mp=new HashMap<>();
        for(int r=0;r<s.length();r++){
            char c=s.charAt(r);
            if(mp.containsKey(c)){
                l=Math.max(l,mp.get(c)+1);
            }
            mp.put(c,r);
            maxlen=Math.max(maxlen,r-l+1);
        }
        return maxlen;
    }
}