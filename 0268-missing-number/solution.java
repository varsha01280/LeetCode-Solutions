class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;
        int target=-1;
        boolean flag;
        for(int i=0;i<nums.length;i++){
            n+=i-nums[i];
        }
        return n;
    }
}
