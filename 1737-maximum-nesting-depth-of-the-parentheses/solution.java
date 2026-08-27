class Solution {
    public int maxDepth(String s) {
        int maxdepth=0;
        int currentdepth=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c=='('){
                currentdepth++;
                maxdepth=Math.max(currentdepth,maxdepth);
            }
            else if(c==')'){
                currentdepth--;
            }
        }
        return maxdepth;
    }
}
