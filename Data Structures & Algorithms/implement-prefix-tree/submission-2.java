public class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean endOfWord = false; 
}

class PrefixTree {

    private TrieNode root;

    public PrefixTree() {
         root = new TrieNode();
    }

    public void insert(String word) {
        TrieNode pointerNode;
        pointerNode = root;
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (pointerNode.children[getIndexOfCharacter(c)] == null) {
                pointerNode.children[getIndexOfCharacter(c)] = new TrieNode();
                pointerNode = pointerNode.children[getIndexOfCharacter(c)];
            } else {
                pointerNode = pointerNode.children[getIndexOfCharacter(c)];
            }
        }

        pointerNode.endOfWord = true;

    }

    public boolean search(String word) {
       TrieNode pointerNode;
        pointerNode = root;
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (pointerNode.children[getIndexOfCharacter(c)] == null) {
                return false;
            } else {
                pointerNode = pointerNode.children[getIndexOfCharacter(c)];
            }
        }

       return pointerNode.endOfWord;
    }

    public boolean startsWith(String prefix) {
        TrieNode cur = root;
        for (char c : prefix.toCharArray()) {
            int i = c - 'a';
            if (cur.children[i] == null) {
                return false;
            }
            cur = cur.children[i];
        }
        return true;
    }

    private int getIndexOfCharacter(char character) {
        return character - 'a';
    }
}
