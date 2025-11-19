char* longestCommonPrefix(char** strs, int strsSize) {
        if (strsSize == 0) return "";

    // Take the first string as reference
    char* prefix = strs[0];

    for (int i = 1; i < strsSize; i++) {
        int j = 0;

        // Compare characters of prefix with current string
        while (prefix[j] && strs[i][j] && prefix[j] == strs[i][j]) {
            j++;
        }

        // Cut the prefix at the point of mismatch
        prefix[j] = '\0';

        // If prefix becomes empty, return immediately
        if (prefix[0] == '\0') return prefix;
    }

    return prefix;
}
