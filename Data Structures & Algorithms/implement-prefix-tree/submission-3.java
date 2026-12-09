class PrefixTree {

    private class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean endOfWord = false;
    }

    private final TrieNode root;
    

    public PrefixTree() {
         root = new TrieNode();
    }

    public void insert(String word) {
        TrieNode pointerNode = root;
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (pointerNode.children[index(c)] == null) {
                // create new node
                pointerNode.children[index(c)] = new TrieNode();
            }
            pointerNode = pointerNode.children[index(c)];
        }
        pointerNode.endOfWord = true;
    }

    public boolean search(String word) {
        TrieNode pointerNode = root;
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (pointerNode.children[index(c)] == null) {
               return false;
            }
            pointerNode = pointerNode.children[index(c)];
        }
        return pointerNode.endOfWord;
    }

    public boolean startsWith(String prefix) {
        TrieNode pointerNode = root;
        for (int i = 0; i < prefix.length(); i++) {
            char c = prefix.charAt(i);
            if (pointerNode.children[index(c)] == null) {
               return false;
            }
            pointerNode = pointerNode.children[index(c)];
        }
        return true;
    }

    private int index(char c) {
        return c - 'a';
    }
}
