/**
 * Return an array of arrays of size *returnSize.
 * The sizes of the arrays are returned as *returnColumnSizes array.
 * Note: Both returned array and *columnSizes array must be malloced, assume caller calls free().
 */void backtrack(int* candidates, int candidatesSize, int target, 
               int index, int* temp, int tempSize, 
               int** result, int* returnSize, int* returnColumnSizes) {

    if (target == 0) {  
        // Found a valid combination
        result[*returnSize] = (int*)malloc(tempSize * sizeof(int));
        memcpy(result[*returnSize], temp, tempSize * sizeof(int));
        returnColumnSizes[*returnSize] = tempSize;
        (*returnSize)++;
        return;
    }

    if (index >= candidatesSize || target < 0)
        return;

    // Choice 1: Include current number
    temp[tempSize] = candidates[index];
    backtrack(candidates, candidatesSize, target - candidates[index],
              index, temp, tempSize + 1, 
              result, returnSize, returnColumnSizes);

    // Choice 2: Skip current number
    backtrack(candidates, candidatesSize, target,
              index + 1, temp, tempSize, 
              result, returnSize, returnColumnSizes);
}
int** combinationSum(int* candidates, int candidatesSize, int target, int* returnSize, int** returnColumnSizes) {
        int** result = (int**)malloc(sizeof(int*) * 200);
    *returnColumnSizes = (int*)malloc(sizeof(int) * 200);

    *returnSize = 0;

    int temp[100];  // stores current combination

    backtrack(candidates, candidatesSize, target, 
              0, temp, 0, 
              result, returnSize, *returnColumnSizes);

    return result;
}
