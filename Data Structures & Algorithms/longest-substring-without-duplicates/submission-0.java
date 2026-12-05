class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int right = 0;
        int length = 0;
        if (s.isEmpty()) {
            return 0;
        }

        Set<Character> set = new HashSet<>();
        while (right < s.length()) {
            char leftChar = s.charAt(left);
            char rightChar = s.charAt(right);
            if (!set.contains(rightChar)) {
                set.add(rightChar);
                right++;
            } else {
                while (set.contains(rightChar)) {
                    // right char has already been seen before, so we need to move the left pointer until it has not 
                    set.remove(s.charAt(left));
                    left++;
                }
            }
            length = Math.max(length, right - left);
        }
        return length;
    }





}
