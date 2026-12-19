class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        StringBuilder string=new StringBuilder();
        for(int i=0;i<n;i++){
            char c=s.charAt(i);
            if(Character.isDigit(c)){
                char prev=s.charAt(i-1);
                char d=(char)(prev+(c-'0'));
                string.append(d);
            }
            else
                string.append(c);
        }
        return string.toString();
    }
}
