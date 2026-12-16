class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        dfs(0, nums, subset, result);
        return result;
    }


    private void dfs(int i, int[] nums, List<Integer> subset, List<List<Integer>> result) {
        // Pruning: if we have length of nums already, we cannot include more elements.
        if (i >= nums.length) {
            result.add(List.copyOf(subset));
            return;
        }

        // Include current number
        subset.add(nums[i]);
        dfs(i+1, nums, subset, result);
        //Don't include current number
        subset.remove(subset.size() - 1);
        dfs(i + 1, nums, subset, result);
    }
}
