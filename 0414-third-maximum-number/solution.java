class Solution {
    public int thirdMax(int[] nums) {
        Integer one=null;
        Integer two=null;
        Integer three=null;
        for(Integer num:nums){
            if(num.equals(one) || num.equals(two) || num.equals(three)){
                continue;
            }
            if(one==null || num>one){
                three=two;
                two=one;
                one=num;
            }
            else if(two==null || num>two){
                three=two;
                two=num;
            }
            else if(three==null ||num>three){
                three=num;
            }
        }
        return three==null ? one :three;
    }
}
