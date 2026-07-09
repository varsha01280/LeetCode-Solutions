class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        int d=0;
        // Create a regex pattern like "^[abc]+$"
        String pattern = "[" + allowed + "]+"; 
        for(String a:words){
            if(a.matches(pattern)){
                d+=1;
            }
        }
        return d;
    }
}
