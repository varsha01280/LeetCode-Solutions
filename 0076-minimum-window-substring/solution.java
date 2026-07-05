class Solution {
    public String minWindow(String s, String t) {
        if (s == null || t == null || s.length() < t.length()) {
            return "";
        }

        // 1. Count frequencies of characters in t
        int[] map = new int[128]; // Supports all ASCII characters
        for (char c : t.toCharArray()) {
            map[c]++;
        }

        int left = 0, right = 0;
        int minLen = Integer.MAX_VALUE;
        int startIndex = 0;
        int count = t.length(); // Total characters we need to match

        // 2. Expand the right pointer
        while (right < s.length()) {
            char rightChar = s.charAt(right);

            // If we still need this character, decrease our required count
            if (map[rightChar] > 0) {
                count--;
            }
            // Reduce the frequency in our map (can go negative if we have extras)
            map[rightChar]--;
            right++;

            // 3. Shrink the left pointer when the window is valid
            while (count == 0) {
                // Update our smallest window tracker
                if (right - left < minLen) {
                    minLen = right - left;
                    startIndex = left;
                }

                char leftChar = s.charAt(left);
                // Put the left character back into the map
                map[leftChar]++;

                // If it becomes positive, it means we actually need it for a valid window
                if (map[leftChar] > 0) {
                    count++;
                }
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(startIndex, startIndex + minLen);
    }
}
