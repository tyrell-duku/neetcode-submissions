class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int maxArea = 0;
        int r = grid.length;
        int c = grid[0].length;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (grid[i][j] == 1) {
                    int islandArea = dfs(i, j, grid);
                    if (maxArea < islandArea) {
                        maxArea = islandArea;
                    }
                }
            }
        }
        return maxArea;
    }

    private List<int[]> getNeighbours(int x, int y, int[][] grid) {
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

    private int dfs(int x, int y, int[][] grid) {
        if (grid[x][y] == 0) {
            return 0;
        }
        grid[x][y] = 0;
        int area = 1;
        for (int[] n: getNeighbours(x,y,grid)) {
            area += dfs(n[0], n[1], grid);
        }
        return area;
    }
}
