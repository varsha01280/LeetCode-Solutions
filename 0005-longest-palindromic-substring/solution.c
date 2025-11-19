char* longestPalindrome(char* s) {
      int len = strlen(s);
    if (len < 2) return s;

    int start = 0;
    int maxLen = 1;

    // Helper function to expand around center
    int expand(int left, int right) {
        while (left >= 0 && right < len && s[left] == s[right]) {
            left--;
            right++;
        }
        return right - left - 1; // final length
    }

    for (int i = 0; i < len; i++) {
        int len1 = expand(i, i);     // odd-length palindrome
        int len2 = expand(i, i + 1); // even-length palindrome

        int currMax = (len1 > len2) ? len1 : len2;

        if (currMax > maxLen) {
            maxLen = currMax;
            start = i - (currMax - 1) / 2;
        }
    }

    char* ans = (char*)malloc(sizeof(char) * (maxLen + 1));
    strncpy(ans, s + start, maxLen);
    ans[maxLen] = '\0';

    return ans;  
}
