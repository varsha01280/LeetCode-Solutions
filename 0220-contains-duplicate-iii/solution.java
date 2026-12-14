class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        TreeSet<Long> hs=new TreeSet<>();
        for(int i=0;i<nums.length;i++){
            long curr=nums[i];
            Long ceil=hs.ceiling(curr-valueDiff);
            if(ceil!=null && ceil<=curr+valueDiff){
                return true;
            }
            hs.add(curr);
            if(hs.size()>indexDiff) hs.remove((long)nums[i-indexDiff]);
        }
        return false;
    }
}
