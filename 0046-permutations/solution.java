class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> al=new ArrayList<>();
        permute(nums,0 ,al);
        return al;
    }
    public void swap(int[] nums,int i,int index){
        int temp=nums[i];
        nums[i]=nums[index];
        nums[index]=temp;
    }
    public void permute(int [] nums,int index, List<List<Integer>> al){
        if(index==nums.length){
            List<Integer> currentpermute=new ArrayList<>();
            for(int num:nums){
                currentpermute.add(num);
            }
            al.add(currentpermute);
        }
        for(int i=index;i<nums.length;i++){
            swap(nums, i,index);
            permute(nums,index+1,al);
            swap(nums,i,index);
        }
    }
}
