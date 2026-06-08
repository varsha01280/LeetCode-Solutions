class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> al=new ArrayList<>();
        List<List<Integer>> ans=new ArrayList<>();
        
        subset(nums,0,ans,al);
        return ans;
    }
    public void subset(int[] nums,int i,List<List<Integer>> ans,List<Integer> al){
        if(i==nums.length){
            ans.add(new ArrayList<>(al));
            return;
        }
        al.add(nums[i]);
        subset(nums,i+1,ans,al);
        al.remove(al.size()-1);
        subset(nums,i+1,ans,al);
    }
}
