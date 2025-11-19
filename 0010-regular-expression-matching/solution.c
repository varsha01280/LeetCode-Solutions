bool isMatch(char* s, char* p) {
        int n = strlen(s);
    int m = strlen(p);

    // DP table
    bool dp[n + 1][m + 1];
    memset(dp, false, sizeof(dp));

    // Empty pattern matches empty string
    dp[0][0] = true;

    // Handle patterns like a*, a*b*, etc. when s is empty
    for (int j = 1; j <= m; j++) {
        if (p[j - 1] == '*' && j >= 2)
            dp[0][j] = dp[0][j - 2];
    }

    // Fill DP table
    for (int i = 1; i <= n; i++) {
        for (int j = 1; j <= m; j++) {

            // If characters match or pattern has '.'
            if (p[j - 1] == s[i - 1] || p[j - 1] == '.') {
                dp[i][j] = dp[i - 1][j - 1];
            }

            // If pattern has '*'
            else if (p[j - 1] == '*' && j >= 2) {

                // Option 1: Use zero of previous character
                dp[i][j] = dp[i][j - 2];

                // Option 2: Use one or more of previous char
                if (p[j - 2] == s[i - 1] || p[j - 2] == '.') {
                    dp[i][j] = dp[i][j] || dp[i - 1][j];
                }
            }
        }
    }

    return dp[n][m];
}
