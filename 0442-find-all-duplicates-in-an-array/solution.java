class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        HashSet<Integer> hs=new HashSet<>();
        ArrayList<Integer> al=new ArrayList<>();
        int n=nums.length;
        for(int num:nums){
            if(hs.contains(num)){
                al.add(num);
            }
            else{
                hs.add(num);
            }
        }
        return al;
    }
}
