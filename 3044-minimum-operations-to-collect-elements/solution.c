int minOperations(int* nums, int numsSize, int k) {
    int operations=0;
    long long int taken=0;
    for(int i=numsSize-1;i>=0;i--){
        int cur_bit=nums[i]-1;
        operations++;
        if(cur_bit<k){
            taken|=(1LL<<cur_bit);
        }
        if(taken==(1LL<<k)-1){
            break;
        }
    }
    return operations;
}
