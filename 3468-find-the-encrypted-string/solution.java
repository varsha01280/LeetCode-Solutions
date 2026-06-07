class Solution {
    public String getEncryptedString(String s, int k) {
        String pl="";
        char[] characters = s.toCharArray();
        for(int i=0;i<s.length();i++){
            char a=s.charAt(i);
            int d=(i+k)%s.length();
            pl=pl+characters[d];
        }
        return pl;
    }
}
