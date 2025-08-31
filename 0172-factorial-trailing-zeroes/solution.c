int trailingZeroes(int n) {
    int fact=1,i,sum=0,c=0;
    
    while(n>0){
       n/=5;
       c+=n;
    }
    return c;
}
