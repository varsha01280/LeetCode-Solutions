bool hasTrailingZeros(int* nums, int numsSize) {
    int i,j,temp,c=0;
    for( i=0;i<numsSize;i++){
        for( j=i+1;j<numsSize;j++){
            if(nums[i]%2==0&&nums[j]%2==0){
                return true;
            }
            }
        }return false;
    }

