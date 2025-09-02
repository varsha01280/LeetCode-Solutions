int missingNumber(int* nums, int numsSize) {
    int a,sum=0,i,fact=1;
     for( i=0;i<numsSize;i++){
         a=nums[i];
        sum+=a;
     }
     fact=(numsSize*(numsSize+1))/2;
     int missing=fact-sum;
     return missing;
}
