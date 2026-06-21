class Solution {
    public int findDuplicate(int[] nums) {
        int n=nums.length;
        int ans=-1;
        int[] count=new int[n+1];
        for(int num:nums){
            count[num]++;
        }
        for(int i=0;i<=n;i++){
            if(count[i]>=2){
                ans=i;
            }

        }
        return ans;
    }
}
