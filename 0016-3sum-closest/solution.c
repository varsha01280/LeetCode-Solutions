int cmpfunc(const void* a, const void* b) {
    return (*(int*)a - *(int*)b);
}
int threeSumClosest(int* nums, int numsSize, int target) {
        // Sort the array
    qsort(nums, numsSize, sizeof(int), cmpfunc);

    // Initialize with a large value
    int closest = nums[0] + nums[1] + nums[2];

    for (int i = 0; i < numsSize - 2; i++) {
        int left = i + 1;
        int right = numsSize - 1;

        while (left < right) {
            int sum = nums[i] + nums[left] + nums[right];

            // If this is closer to target, update
            if (abs(sum - target) < abs(closest - target)) {
                closest = sum;
            }

            // Move pointers
            if (sum < target)
                left++;
            else if (sum > target)
                right--;
            else
                return sum; // Exact match found
        }
    }

    return closest;
}

