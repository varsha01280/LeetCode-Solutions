class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> hs=new HashSet<>();
        for(int num:nums){
            hs.add(num);
        }
        //int answer=-1;
        for(int i=nums.length-1;i>=0;i--){
            int reverse=reversedigit(nums[i]);
            if(!hs.contains(reverse)){
               return nums[i];
            }
        }
        return -1;
    }
    public int reversedigit(int num){
        int rev=0;
        while(num>0){
            int lastDigit=num%10;
            rev=(rev*10)+lastDigit;
            num=num/10;
        }
        return rev;
    } 
}
