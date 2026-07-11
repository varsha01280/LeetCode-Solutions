class Solution {
    public long sumAndMultiply(int n) {
        long x=0;
        long sum=0;
        long mul=1;
        while(n>0){
            int r=n%10;
            if(r!=0){
                x=x+(r*mul);
                sum+=r;
                mul*=10;
            }
            n=n/10;
        }
        return x*sum;
    }
}
