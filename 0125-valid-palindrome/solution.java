class Solution {
    public boolean isPalindrome(String s) {
        int left=0;
        int right=s.length()-1;
        String ori=s;
        while(left<right){
            while (left < right) {
            // 1. Move left pointer if the character is not a letter or a digit
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            
            // 2. Move right pointer if the character is not a letter or a digit
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }
            
            // 3. Compare the characters (converted to lowercase)
            char leftChar = Character.toLowerCase(s.charAt(left));
            char rightChar = Character.toLowerCase(s.charAt(right));
            
            if (leftChar != rightChar) {
                return false; // Not a palindrome
            }

            left++;
            right--;
        }
        }return true;
       
    }
}
