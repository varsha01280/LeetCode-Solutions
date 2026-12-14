class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        hm.put(0,1);
        int currentsum=0;
        int sub=0;
        for(int num:nums){
            currentsum+=num;
            if(hm.containsKey(currentsum-k)){
                sub+=hm.get(currentsum-k);
            }
            hm.put(currentsum,hm.getOrDefault(currentsum,0)+1);
        }
        return sub;
    }

}
