class Solution {
    public long gcdSum(int[] nums) {
        int max=0;
        int n=nums.length;
        int[] prefixgcd=new int[n];
        for(int i=0;i<n;i++){
            max=Math.max(max,nums[i]);
            prefixgcd[i]=gcd(nums[i],max);
        }
        // for(int i=0;i<n-1;i++){
        //     for(int j=0;j<n-1-i;j++){
        //         if(prefixgcd[j]>prefixgcd[j+1]){
        //             int temp=prefixgcd[j];
        //             prefixgcd[j]=prefixgcd[j+1];
        //             prefixgcd[j+1]=temp;
        //         }
        //     }
        // }
        Arrays.sort(prefixgcd);
        long total=0;
        int left=0;
        int right=n-1;
        while(left<right){
            total+=gcd(prefixgcd[left],prefixgcd[right]);
            left++;
            right--;
        }
        return total;
    }
    public int gcd(int num,int max){
        return max==0 ? num:gcd(max,num%max);
    }
}
