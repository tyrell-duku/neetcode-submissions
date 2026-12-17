class Solution:
    def combinationSum(self, nums: List[int], target: int) -> List[List[int]]:
        def dfs(nums: List[int], target: int, startingIndex: int, seenSoFar: List[int], sumSoFar: int, combinations: List[int]):
            if sumSoFar == target:
                # Base case -- return
                combinations.append(deepcopy(seenSoFar))
                return
            # Base case 2 -- cannot make target so we return 

            if sumSoFar > target:
                return
            # Try each solution
            for i in range(startingIndex, len(nums)):
                if nums[i] + sumSoFar > target:
                    continue
                seenSoFar.append(nums[i])
                dfs(nums, target, i, seenSoFar, sumSoFar + nums[i],  combinations)
                seenSoFar.pop()
        
        solution = []
        dfs(nums, target, 0, [], 0, solution)
        return solution

        