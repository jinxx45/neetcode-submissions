class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        int left = 0;
        int right = 0;
        int longestWindow = 0;
        HashSet<Character> seen = new HashSet<>();
        while (right < s.length()) {
            while (seen.contains(s.charAt(right))) {
                seen.remove(s.charAt(left));
                left++;
            }
            seen.add(s.charAt(right));
            longestWindow = Math.max(longestWindow, (right - left + 1));
            right++;
        }
        return longestWindow;
    }
}