class Solution {
    public int sumOfUnique(int[] nums) {
        HashSet<Integer> hs=new HashSet<>();
        int totalsum=0;
        int arrayvalue=0;
        int[] freq=new int[101];
        for(int num:nums){
            freq[num]++;
        }
        for(int num:nums){
            if(freq[num]==1){
                arrayvalue+=num;
            }
        }
        return arrayvalue;
    }
}
