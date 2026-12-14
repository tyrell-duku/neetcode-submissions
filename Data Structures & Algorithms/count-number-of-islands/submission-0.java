class Solution {
    public int numIslands(char[][] grid) {
        int islands = 0;
        int numRows = grid.length;
        int numCols = grid[0].length;
        for (int r = 0; r < numRows; r++) {
            for (int c = 0; c < numCols; c++) {
                if (grid[r][c] == '1') {
                    dfs(r,c,grid);
                    islands++;
                }
            }
        }
        return islands;
    }

    private void dfs(int x, int y, char[][] grid) {
        // If the grid coord is water, skip
        if (grid[x][y] == '0') {
            return;
        }
        // If land, we sink it and then visit neighours
        grid[x][y] = '0';
        for (int[] coords : getNeighbours(x,y,grid)) {
            dfs(coords[0], coords[1], grid);
        }
    }

    private List<int[]> getNeighbours(int x, int y, char[][] grid) {
        List<int[]> neighbours = new ArrayList<>();
        int[] deltaRows = new int[]{-1, 0, 1, 0};
        int[] deltaCols = new int[]{0, 1, 0, -1};

        for (int i = 0; i < deltaRows.length; i++) {
            int dr = deltaRows[i];
            int dc = deltaCols[i];
            int newR = x + dr;
            int newC = y + dc;
            boolean withinGrid = newR >= 0 && newR < grid.length && newC >= 0 && newC < grid[0].length;
            if (withinGrid) {
                neighbours.add(new int[]{newR, newC});
            }
        }

        return neighbours;

    }


}
