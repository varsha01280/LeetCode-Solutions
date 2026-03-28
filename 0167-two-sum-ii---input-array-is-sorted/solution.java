class Solution {
    public int[] twoSum(int[] numbers, int target) {
        // time limit exceeded runtime 421 ms
        // int[] arr=new int[2];
        // for(int i=0;i<numbers.length;i++){
        //     for(int j=i+1;j<numbers.length;j++){
        //         if(numbers[i]+numbers[j]==target){
        //             arr[0]=i+1;
        //             arr[1]=j+1;
        //             return arr;
        //         }
        //     }
        // }
        // return arr;

        int n=numbers.length;
        int left=0;
        int right=n-1;
        while(left<right){
            if(numbers[left]+numbers[right]==target){
                return new int[]{left+1,right+1};
            }
            else if(numbers[left]+numbers[right]>target){
                right--;
            }
            else{
                left++;
            }
        }
        return new int[]{0,0};
    }
}
