class Solution {
    public int partitionString(String s) {
       List<List<Character>> l=new ArrayList<>();
       l.add(new ArrayList<>());
       for(char c:s.toCharArray()){
        List<Character> current=l.get(l.size()-1);//gets last list created
        if(current.contains(c)){
            current=new ArrayList<>();
            l.add(current);
        }
        current.add(c);
       } 
        return l.size();
    }
}
