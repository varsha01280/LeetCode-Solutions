class Solution {
    public int missingMultiple(int[] nums, int k) {
        HashSet<Integer> hs=new HashSet<>();
        for(int num:nums){
            hs.add(num);
        }
        int multiple = k;
        while (hs.contains(multiple)) {
            multiple += k;
        }
        return multiple;
    }
}
