int search(int* nums, int numsSize, int target) {
    int pos=-1,flag=0;
    for(int i=0;i<numsSize;i++){
        if(target==nums[i]){
                flag=1;
                pos=i;
                break;
        }
    }
    if(flag!=0){
        return pos;
    }
    else{
        return -1;
    }
}
