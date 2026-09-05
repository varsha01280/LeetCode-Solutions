class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int n=nums.length;
        int[] SuffixMin=new int[n];
        SuffixMin[n-1]=nums[n-1];
        for(int i=n-2;i>=0;i--){
            SuffixMin[i]=Math.min(SuffixMin[i+1],nums[i]);
        }
        int PrefixMax= nums[0];
        for(int i=0;i<n;i++){
            PrefixMax=Math.max(PrefixMax,nums[i]);
            if(PrefixMax-SuffixMin[i]<=k){
                return i;
            }
        }
        return -1;
    }
}
