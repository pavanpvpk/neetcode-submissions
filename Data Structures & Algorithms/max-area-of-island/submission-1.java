class Solution {

    int[][] dirs = {{0,1},{0,-1}, {1,0}, {-1,0}};
    public int maxAreaOfIsland(int[][] grid) {
        int max = 0;

        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++){

                if(grid[i][j] == 1) {
                    int area = dfs(i, j, grid);
                    max = Math.max(max, area);
                }
            }
        }

        return max;
    }


    private int dfs(int r, int c, int[][] grid) {
        if(r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || grid[r][c] == 0) {
            return 0;
        }

        int area = grid[r][c];

        grid[r][c] = 0;

        for(int[] dir : dirs) {
            area += dfs(r+dir[0], c+dir[1], grid);
        }

        return area;
    }
}
