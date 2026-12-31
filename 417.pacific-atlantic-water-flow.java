/*
 * @lc app=leetcode id=417 lang=java
 *
 * [417] Pacific Atlantic Water Flow
 */

// @lc code=start

import java.util.ArrayList;
import java.util.List;

class Solution {
    private static final int[][] DIRS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int rows = heights.length, cols = heights[0].length;
        boolean[][] pacific = new boolean[rows][cols];
        boolean[][] atlantic = new boolean[rows][cols];

        for(int i = 0 ; i < rows ; i++){
            dfs(heights, i, 0, pacific);
            dfs(heights, i, cols - 1, atlantic);
        }
        for(int j = 0 ; j < cols ; j++){
            dfs(heights, 0, j, pacific);
            dfs(heights, rows - 1, j, atlantic);
        }

        List<List<Integer>> ans = new ArrayList<>();
        for(int i = 0 ; i < rows ; i++){
            for(int j = 0 ; j < cols ; j++){
                if(pacific[i][j] && atlantic[i][j])
                    ans.add(List.of(i, j));
            }
        }
        return ans;
    }

    private void dfs(int[][] heights, int r, int c, boolean[][] ocean){
        if(ocean[r][c])
            return;
        ocean[r][c] = true;
        for(int[] d : DIRS){
            int nr = r + d[0], nc = c + d[1];
            if(nr >= 0 && nr < heights.length && nc >= 0 && nc < heights[0].length
                    && !ocean[nr][nc] && heights[nr][nc] >= heights[r][c]){
                dfs(heights, nr, nc, ocean);
            }
        }
    }
}
// @lc code=end

