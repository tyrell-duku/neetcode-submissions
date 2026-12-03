class Solution {
    public int longestConsecutive(int[] nums) {
        int longest = 0;
        Set<Integer> numsSet = new HashSet<>();
        for (int i : nums) {
            numsSet.add(i);
        }

        for (int num : nums) {
            int initialNum = num;
            int current = 1;
            if (!numsSet.contains(initialNum - 1)) {
                while (numsSet.contains(initialNum + current)) {
                    current++;
                }             
            }

            if (current > longest) {
                longest = current;
            }
        }

        return longest;
    }
}
