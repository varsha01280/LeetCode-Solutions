class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if(strs==null || strs.length==0){
            return new ArrayList<>();
        }
        Map<String,List<String>> map=new HashMap<>();
        for(String str:strs){
            char[] charArray=str.toCharArray();
            Arrays.sort(charArray);
            String sortedkey=new String(charArray);

            if(!map.containsKey(sortedkey)){
                map.put(sortedkey,new ArrayList<>());
            }
            map.get(sortedkey).add(str);
        }
        return new ArrayList<>(map.values());
    }
}
