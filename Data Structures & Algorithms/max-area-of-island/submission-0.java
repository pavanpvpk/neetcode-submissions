class Solution {

    int[][] dirs = {{0,1}, {0,-1}, {1,0}, {-1,0}};
    public int maxAreaOfIsland(int[][] grid) {

        int r = grid.length, c = grid[0].length;
        int maxArea = 0;

        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++) {
                if(grid[i][j] == 1) {
                    maxArea = Math.max(maxArea, dfs(grid, i, j));
                }
            }
        }

        return maxArea;
        
    }


    private int dfs(int[][] grid, int row, int col) {
        if(row < 0 || row >= grid.length || col < 0 || col >= grid[0].length || grid[row][col] == 0) {
            return 0;
        }

        int area = grid[row][col];

        grid[row][col] = 0;

        for(int[] d : dirs) {
            area += dfs(grid, row+d[0], col+d[1]);
        }

        return area;

    }
}
