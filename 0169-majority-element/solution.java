class Solution {
    public int majorityElement(int[] nums) {
        
        //int n=nums.length;
        Arrays.sort(nums);
        return nums[nums.length/2];
        // this can be used but the runtime jumps to 1444 ms so avoid this
        // for(int i=0;i<n;i++){  
        //     int count=0; 
        //     for(int j=0;j<n;j++){                                  
        //         if(nums[i]==nums[j]){
        //             count++;
        //         }
        //     }
        //     if (count>n/2){
        //         return nums[i];
        //     }
        // }
        // return -1;

        //or these method using hashmap
        // HashMap<Integer,Integer> hm=new HashMap<>();
        // for (int i=0;i<n;i++){
        //     hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
        // }
        // for(int i:hm.keySet()){
        //     if(hm.get(i)>nums.length/2){
        //         return i;
        //     }
        // }
        // return -1;
    }
}
