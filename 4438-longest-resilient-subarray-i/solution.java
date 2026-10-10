class Solution {
    public int resilientSubarray(int[] nums, int k) {
        int max=0, current=0, prevrem=-1;
        for(int x:nums){
            int rem=(x%k+k)%k;
            current=(rem==prevrem)? current+1:1;
            prevrem=rem;
            int len=(rem==0)? current:1+(k/gcd(rem,k))*((current-1)/(k/gcd(rem,k)));
            if(len>max)max=len;
        }
        return max;
    }
    private int gcd(int a, int b){
        return b==0? a: gcd(b,a%b);
    }
}
