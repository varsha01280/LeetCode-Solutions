class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder string=new StringBuilder();
        boolean result=false;
        for(int i=0;i<words.length;i++){
            string.append(words[i]);
            if(s.equals(string.toString())){
                result=true;
            }
        }
        return result;
    }
}
