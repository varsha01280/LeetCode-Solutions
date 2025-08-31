int getDigitSquareSum(int x){
int sum=0,rem;
while(x>0){
    rem=x%10;
    sum+=rem*rem;
    x/=10;
}
return sum;
}
bool isHappy(int n) {
    int slow=n;
    int fast=n;
    do{
        slow=getDigitSquareSum(slow);
        fast=getDigitSquareSum(fast);
        fast=getDigitSquareSum(fast);
    }while(slow!=fast);
    if(slow==1){
        return true;
    }return false;
}
