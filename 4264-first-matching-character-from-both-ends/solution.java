class Solution {
    public int firstMatchingIndex(String s) {
        int left=0;
        int right=s.length()-1;
        int index=-1;
        while(left<=right){
            if(s.charAt(left)==s.charAt(right)){
                index=left;
                break;
            }
            left++;
            right--;
        }
        return index;
    }
}
