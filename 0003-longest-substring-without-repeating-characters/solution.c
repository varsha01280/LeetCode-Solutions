int lengthOfLongestSubstring(char* s) {
        int lastIndex[256];
    
    // Initialize all characters as not seen
    for(int i = 0; i < 256; i++)
        lastIndex[i] = -1;
    
    int maxLen = 0;
    int start = 0;   // start of current window
    
    for(int i = 0; s[i] != '\0'; i++) {
        char c = s[i];

        // If character has appeared and is inside the current window
        if(lastIndex[c] >= start) {
            start = lastIndex[c] + 1;
        }

        // Update last seen position
        lastIndex[c] = i;

        // Update max length
        int currLen = i - start + 1;
        if(currLen > maxLen)
            maxLen = currLen;
    }
    
    return maxLen;
}
