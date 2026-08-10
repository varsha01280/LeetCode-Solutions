class Solution {
    public int[] validSequence(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();

        // last[i] stores the max length of word2's suffix that can match a subsequence in word1[i...]
        int[] last = new int[n + 1];
        int j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            if (j >= 0 && word1.charAt(i) == word2.charAt(j)) {
                j--;
            }
            last[i] = m - 1 - j;
        }

        int[] result = new int[m];
        boolean changed = false;
        j = 0; // Pointer for word2

        for (int i = 0; i < n && j < m; i++) {
            // Case 1: Exact character match
            if (word1.charAt(i) == word2.charAt(j)) {
                result[j] = i;
                j++;
            } 
            // Case 2: Mismatch, but we can change word1[i] to match word2[j]
            else if (!changed && last[i + 1] >= m - (j + 1)) {
                result[j] = i;
                changed = true;
                j++;
            }
        }

        // If we successfully matched all characters of word2, return result
        return j == m ? result : new int[0];
    }
}
