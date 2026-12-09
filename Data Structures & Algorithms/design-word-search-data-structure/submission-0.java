class WordDictionary {

    private class WDNode {
        boolean endOfWord = false;
        WDNode[] children = new WDNode[26];
    }

    WDNode root;

    public WordDictionary() {
        root = new WDNode();
    }

    public void addWord(String word) {
WDNode pointerNode = root;
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (pointerNode.children[index(c)] == null) {
                // create new node
                pointerNode.children[index(c)] = new WDNode();
            }
            pointerNode = pointerNode.children[index(c)];
        }
        pointerNode.endOfWord = true;
    }

    public boolean search(String word) {
        return dfs(root, 0, word);
    }

    private boolean dfs(WDNode node, int index, String word) {
        if (index == word.length()) {
            return node.endOfWord;
        }

        char c = word.charAt(index);
        if (c == '.') {
            for (int i = 0; i < node.children.length; i++) {
                WDNode chld = node.children[i];
                if (chld != null && dfs(chld, index + 1, word)) {
                    return true;
                }
            }
        return false;
        }
        WDNode chld = node.children[c - 'a'];
        if (chld == null) {
            return false;
        }
        
        return dfs(chld, index + 1, word);
    }

    private int index(char c) {
        return c - 'a';
    }
}
