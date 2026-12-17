class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> answer = new ArrayList<>();
        // 1. Sort the array to group duplicates and allow early pruning
        Arrays.sort(candidates); 
        dfs(candidates, target, 0, 0, new ArrayList<>(), answer);
        return answer;
    }

    private void dfs(int[] candidates, int target, int startingIndex, int sumSoFar, List<Integer> path, List<List<Integer>> allPaths) {
        if (sumSoFar == target) {
            allPaths.add(new ArrayList<>(path));
            return;
        }

        for (int i = startingIndex; i < candidates.length; i++) {
            // 2. Skip duplicate elements at the same tree depth
            if (i > startingIndex && candidates[i] == candidates[i - 1]) {
                continue;
            }

            // 3. Since the array is sorted, no subsequent elements can fit
            if (sumSoFar + candidates[i] > target) {
                break; 
            }

            // 4. Use 'i' (not startingIndex) and pass 'i + 1' to prevent reusing the same element
            path.add(candidates[i]);
            dfs(candidates, target, i + 1, sumSoFar + candidates[i], path, allPaths);
            path.remove(path.size() - 1);
        }
    }
}
