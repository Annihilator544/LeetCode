/*
 * @lc app=leetcode id=79 lang=java
 *
 * [79] Word Search
 */

// @lc code=start
class Solution {
    public boolean exist(char[][] board, String word) {
        int height = board.length;
        int width = board[0].length;
        for(int i = 0; i < height; i++){
            for(int j = 0; j < width; j++){
                if (backtrack(i, j, word, board, 0)) {
                    return true;
                }
            }   
        }
        return false;
    }
    public boolean backtrack(int startHeight, int startWidth, String search, char[][] board, int strPos){
        if(startHeight < 0 || startHeight >= board.length || startWidth < 0 || startWidth >= board[0].length)
            return false;
        boolean isHavingString = search.charAt(strPos) == board[startHeight][startWidth];
        if(!isHavingString)
            return false;
        if(search.length() - 1 == strPos){
            return true;
        }
        char temp = board[startHeight][startWidth];
        board[startHeight][startWidth] = '#'; 
        boolean found = backtrack(startHeight - 1, startWidth, search, board, strPos + 1) ||
        backtrack(startHeight + 1, startWidth, search, board, strPos + 1) ||
        backtrack(startHeight, startWidth - 1, search, board, strPos + 1) ||
        backtrack(startHeight, startWidth + 1, search, board, strPos + 1);
        board[startHeight][startWidth] = temp; 
        return found;
    }
}
// @lc code=end

