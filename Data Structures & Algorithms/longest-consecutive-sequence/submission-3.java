class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numSet = new HashSet<>(nums.length);
        for (int num : nums) {
            numSet.add(num);
        }

        int result = 0;
        for (int num : numSet) {
            if (!numSet.contains(num - 1)) {
                int longestConsecutiveSeries = 0;
                int current = num;
                while (numSet.contains(current)) {
                    current++;
                    longestConsecutiveSeries++;
                }
                result = Math.max(result, longestConsecutiveSeries);
            }
        }
        return result;
    }
}