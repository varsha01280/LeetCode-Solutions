class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        int palindrome=x;
        int digit=0;
        int sum=0;
        while(x!=0){  // x>0
            sum=x%10;
            digit=(digit*10)+sum;
            x=x/10;
        }
        return digit==palindrome;  //if(digit==palindrome){ return true} ; //return false;
    }
}
