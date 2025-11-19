int maxArea(int* height, int heightSize) {
      int left = 0;
    int right = heightSize - 1;
    int maxWater = 0;

    while (left < right) {
        // Height of the container = smaller of the two lines
        int h = height[left] < height[right] ? height[left] : height[right];

        // Width = distance between the two pointers
        int width = right - left;

        // Calculate current area
        int area = h * width;

        // Update maximum
        if (area > maxWater)
            maxWater = area;

        // Move the shorter line inward
        if (height[left] < height[right])
            left++;
        else
            right--;
    }

    return maxWater;  
}
