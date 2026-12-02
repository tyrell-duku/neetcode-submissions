class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String, List<String>> ssta = new HashMap<>();
        List<List<String>> anagrams = new ArrayList<>();

        for (String s : strs) {
            String original = s;
            String sorted = sortString(s);
            if (ssta.containsKey(sorted)) {
                List<String> as = ssta.get(sorted);
                as.add(original);
                ssta.remove(sorted);
                ssta.put(sorted, as);
            } else {
                List<String> newAnagramList = new ArrayList<String>();
                newAnagramList.add(original);
                ssta.put(sorted,newAnagramList);
            }
        }

        for (List<String> anas : ssta.values()) {
            anagrams.add(anas);
        }
        return anagrams;
        
    }

    private String sortString(String input) {
        char[] chars = input.toCharArray();
        Arrays.sort(chars);
        String sorted = new String(chars);
        return sorted;
    }



}
