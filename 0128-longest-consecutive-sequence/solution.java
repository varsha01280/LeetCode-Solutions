class Solution {
    public int longestConsecutive(int[] nums) {
        int max = 0;
        Set<Integer> hs = new HashSet<>();
        if (nums == null || nums.length == 0) {
            return 0;
        }
        for (int num : nums) {
            hs.add(num);
        }
        for (int num : hs) {
            if (!hs.contains(num - 1)) {
                int currentsum = num;
                int currentStreak = 1;
            
            while (hs.contains(currentsum + 1)) {
                currentsum += 1;
                currentStreak += 1;
            }
            max = Math.max(max, currentStreak);
            }
        }
        return max;
    }
}
