class Solution {
    public int[] findErrorNums(int[] nums) {
        int n = nums.length;
         int[] arr=new int[2];
        // int[] arr1=new int[n];
        // int[] arr2=new int[2];
        int[] count=new int[n+1];
        for(int num:nums){
            count[num]++;
        }
        for(int i=1;i<=n;i++){
            if(count[i]==2){
                arr[0]=i;
            }
            else if(count[i]==0){
                arr[1]=i;
            }
            else{
                continue;
            }
        }
        return arr;
    }
}
