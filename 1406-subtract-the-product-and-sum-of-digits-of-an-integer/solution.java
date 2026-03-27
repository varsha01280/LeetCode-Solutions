class Solution {
    public int subtractProductAndSum(int n) {
        int sum=0;
        int pro=1;
        int digit=0;
        while(n>0){
            int rem= n % 10;
            pro=pro*rem;
            sum=sum+rem;
            digit=(digit*10)+rem;
            n=n/10;
        }
        return pro-sum;
    }
}
