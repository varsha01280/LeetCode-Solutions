class Solution {
    public int countPrefixes(String[] words, String s) {
        //HashSet<Character> hs=new HashSet<>();
        int count=0;
        for(String word:words){
            if(s.startsWith(word)){
                count++;
            }
        }
        return count;
    }
}
