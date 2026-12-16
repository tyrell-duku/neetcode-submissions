class Solution {

    public boolean exist(char[][] board, String word) {
        // Treat every place on the board as a starting solution
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (dfs(i,j, board, word, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(int i, int j, char[][] board, String word, int wordI) {
        if (board[i][j] != word.charAt(wordI)) {
            return false;
        }

        // Base case: at last letter
        if (board[i][j] == word.charAt(word.length() - 1) && wordI == word.length() - 1) {
            return true;
        }
        char currentCharacter = board[i][j];
        board[i][j] = '*';

        // Go through each letter and attempt to get a solution
        List<int[]> neighbouringLetters = getNeighbours(i, j, board);
        for (int[] nls: neighbouringLetters) {
            if (dfs(nls[0], nls[1], board, word, wordI + 1)) {
                return true;
            }
        }
        board[i][j] = currentCharacter;
        return false;
    }

    private List<int[]> getNeighbours(int i, int j, char[][] board) {
        List<int[]> neighbours = new ArrayList<>();
        int rs = board.length;
        int cs = board[0].length;
        int[] deltaR = new int[]{1, 0, -1, 0};
        int[] deltaC = new int[]{0, -1, 0, 1};
        for (int x = 0; x < deltaR.length; x++) {
            int changeI = i + deltaR[x];
            int changeJ = j + deltaC[x];
            if ((changeI >= 0 && changeI < board.length) && (changeJ >= 0 && changeJ < board[0].length)) {
                neighbours.add(new int[]{changeI, changeJ});
            }
        }
        return neighbours;
    }
}
