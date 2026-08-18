class Solution {
    public int largestInteger(int[] nums, int k) {
        int n=nums.length;
        if(k==n){
            int maxval=-1;
            for(int num:nums){
                maxval=Math.max(maxval,num);
            }
            return maxval;
        }
        Map<Integer,Integer> countmap=new HashMap<>();
        for(int num:nums){
            countmap.put(num,countmap.getOrDefault(num,0)+1);
        }
        if(k==1){
            int maxval=-1;
            for(Map.Entry<Integer,Integer> entry:countmap.entrySet()){
                if(entry.getValue()==1){
                maxval=Math.max(maxval,entry.getKey());
                }
            }
            return maxval;
        }
        int ans=-1;
        if(countmap.get(nums[0])==1){
            ans=Math.max(ans,nums[0]);
        }
        if(countmap.get(nums[n-1])==1){
            ans=Math.max(ans,nums[n-1]);
        }
        return ans;
    }
}
