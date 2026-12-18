class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> results = new ArrayList<>();
        dfs(s, 0, new ArrayList<>(), results);
        return results;
    }

    public void dfs(String s, int start, List<String> pathSoFar, List<List<String>> results) {

        if (start == s.length()) {
            results.add(List.copyOf(pathSoFar));
            return;
        }

        for (int i = start + 1; i <= s.length(); i++) {
            String substring = s.substring(start, i);
            if (!isPalindrome(substring)) {
                continue;
            }
            pathSoFar.add(substring);
            dfs(s, i, pathSoFar, results);
            pathSoFar.remove(pathSoFar.size() - 1);
        }
    }

    public static boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            char l = s.charAt(left);
            char r = s.charAt(right);
            if (l == r) {
                left++;
                right--;
            } else {
                return false;
            }
        }
        return true;
    }
}
