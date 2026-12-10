class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n=nums.length;
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<n;i++){
            hm.put(nums[i],i);
        }
        for(int[] op:operations){
            int oldval=op[0];
            int newval=op[1];
            int index=hm.remove(op[0]);
            nums[index]=newval;
            hm.put(newval,index);
        }
        return nums;
    }
}
