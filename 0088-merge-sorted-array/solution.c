void merge(int* nums1, int nums1Size, int m, int* nums2, int nums2Size, int n) {
        int i = m - 1;       // Last index of nums1 elements
    int j = n - 1;       // Last index of nums2
    int k = m + n - 1;   // Last index of nums1 total space

    while (i >= 0 && j >= 0) {
        if (nums1[i] > nums2[j]) {
            nums1[k--] = nums1[i--];
        } else {
            nums1[k--] = nums2[j--];
        }
    }

    // Copy remaining elements of nums2 if any
    while (j >= 0) {
        nums1[k--] = nums2[j--];
    }
}
