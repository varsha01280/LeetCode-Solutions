class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        HashSet<Integer> hs=new HashSet<>();
        ArrayList<Integer> al=new ArrayList<>();
        int n=nums.length;
        int[] arr=new int[n];
        for(int i=1;i<=n;i++){
            arr[i-1]=i;
        }
        for(int num:nums){
            hs.add(num);
        }
        for(int num:arr){
            if(hs.contains(num)){
                continue;
            }
            else{
                al.add(num);
            }
        }
        return al;
    }
}
