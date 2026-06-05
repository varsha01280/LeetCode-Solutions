class Solution {
    public String reversePrefix(String word, char ch) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<word.length();i++){
            char current=word.charAt(i);
            sb.append(current);
            if(current==ch){
                sb.reverse();
                sb.append(word.substring(i+1));
                break;
            }
        }
        return sb.toString();
    }
}
