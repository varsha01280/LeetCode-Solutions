class Solution {
    public int residuePrefixes(String s) {
        HashSet<Character> hs=new HashSet<>();
        int count=0;
        for(int i=0;i<s.length();i++){
            hs.add(s.charAt(i));
            int prefixsum=i+1;
            if(hs.size()==(prefixsum%3)){
                count++;
            }
        }
        return count;
    }
}
