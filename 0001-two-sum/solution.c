/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* twoSum(int* arr, int n, int target, int* returnSize) {
    *returnSize = 2;
    int *pos=(int*)malloc(2*sizeof(int));
    for(int i=1;i<n;i++){
       for(int j=i;j<n;j++){
        if(arr[j]+arr[j-i]==target){
            pos[0]=j-i;
            pos[1]=j;
            return pos;
        }
       }
    }
    return NULL;
}
