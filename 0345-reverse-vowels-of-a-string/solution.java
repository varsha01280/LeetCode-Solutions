class Solution {
    public String reverseVowels(String s) {
        String vowels="aeiouAEIOU";
        StringBuilder sb=new StringBuilder(s);
        int left=0;
        int right=s.length()-1;
        while(left<right){
            while(left<right && vowels.indexOf(s.charAt(left))==-1){
                left++;
            }
            while(left<right && vowels.indexOf(s.charAt(right))==-1){
                right--;
            }
            char temp=s.charAt(left);
            sb.setCharAt(left,s.charAt(right));
            sb.setCharAt(right,s.charAt(left));

            left++;
            right--;
        }
        return sb.toString();
    }
}
