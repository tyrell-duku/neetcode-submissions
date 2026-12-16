class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> pathSoFar = new ArrayList<>();
        dfs(nums, 0, target, pathSoFar, 0, result);
        return result;
    }

    private void dfs(int[] nums, int start, int target, List<Integer> pathSoFar, int sumSoFar, List<List<Integer>> result) {
        // Complete answer: we have already achieved target
        if (sumSoFar == target) {
            result.add(List.copyOf(pathSoFar));
            return;
        }

        if (sumSoFar > target) {
            // Can never add more numbers
            return;
        } 

        for (int i = start; i < nums.length; i++) {
            if (sumSoFar + nums[i] > target) {
                continue;
            }
            pathSoFar.add(nums[i]);
            dfs(nums, i, target, pathSoFar, sumSoFar + nums[i], result);
            pathSoFar.remove(pathSoFar.size() - 1);
        }

    }
}
