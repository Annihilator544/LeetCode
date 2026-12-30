/*
 * @lc app=leetcode id=200 lang=java
 *
 * [200] Number of Islands
 */

// @lc code=start
class Solution {
    public int numIslands(char[][] grid) {
        int length = grid.length;
        int width = grid[0].length;
        int islandCount = 0;
        for(int i = 0; i < length; i++ ){
            for(int j = 0; j < width; j++ ){
                if(grid[i][j] == '1'){
                    islandCount++;
                    dfs(grid, i, j, length, width);
                }
            }
        }
        return islandCount;
    }
    public void dfs(char[][] grid, int i, int j, int length, int width){
        if(i >= length || j >= width || i < 0 || j < 0 || grid[i][j] == '0'){
            return;
        }
        grid[i][j] = '0';
        dfs(grid, i - 1, j, length, width);
        dfs(grid, i + 1, j, length, width);
        dfs(grid, i, j - 1, length, width);
        dfs(grid, i, j + 1, length, width);
        return;
    }
}
// @lc code=end

