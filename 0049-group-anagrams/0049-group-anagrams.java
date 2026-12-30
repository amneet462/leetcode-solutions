class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>>mp=new HashMap<>();
        for(String s:strs){
            char[]arr=s.toCharArray();
            Arrays.sort(arr);
            String Key=new String(arr);
            if(!mp.containsKey(Key)){
                mp.put(Key,new ArrayList<>());
            }
            mp.get(Key).add(s);
        }
        return new ArrayList<>(mp.values());
    }
}