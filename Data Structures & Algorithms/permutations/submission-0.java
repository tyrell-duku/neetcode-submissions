class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> answer = new ArrayList<>();
        dfs(nums, new ArrayList<>(), answer, new boolean[nums.length]);
        return answer;
    }

    public void dfs(int[] nums, List<Integer> soFar, List<List<Integer>> result, boolean[] indexesSoFar) {
        // Base case: at length.
        if (soFar.size() == nums.length) {
            result.add(List.copyOf(soFar));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (indexesSoFar[i]) {
                continue;
            }
            // Mark i as used
            indexesSoFar[i] = true;
            soFar.add(nums[i]);
            dfs(nums, soFar, result, indexesSoFar);
            soFar.remove(soFar.size() - 1);
            indexesSoFar[i] = false;

        }
    }
}
