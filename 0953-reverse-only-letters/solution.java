class Solution {
    public String reverseOnlyLetters(String s) {
        StringBuilder sb =new StringBuilder(s);
        int left=0;
        int right=s.length()-1;
        while(left<right){
            while(left<right && !Character.isLetter(s.charAt(left))){
                left++;
            }
            while(left<right && !Character.isLetter(s.charAt(right))){
                right--;
            }
            char temp=sb.charAt(left);
            sb.setCharAt(left,s.charAt(right));
            sb.setCharAt(right,s.charAt(left));
            left++;
            right--;
        }
        return sb.toString();
    }
}
