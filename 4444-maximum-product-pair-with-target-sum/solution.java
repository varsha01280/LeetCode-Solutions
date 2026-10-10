class Solution {
    public int[] maxProductPair(int[] nums, int target) {
        long max=Long.MIN_VALUE;
        int n=nums.length;
        int[] arr={-1,-1};
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i!=j && nums[i]+nums[j]==target && nums[i]>nums[j]){
                    long product=(long) nums[i]*nums[j];
                    if(product>max){
                        max=product;
                        arr=new int[]{i,j};
                    }
                }
            }
        }
        return arr;
    }
}
