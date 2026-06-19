class Solution {
    public void moveZeroes(int[] nums) {
        int n = nums.length;
        //int[] arr=new int[n];
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (nums[i] == 0) {
                    if (nums[j] != 0) {
                        nums[i] = nums[j];
                        nums[j] = 0;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
    }
}
