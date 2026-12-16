/*
 * @lc app=leetcode id=51 lang=java
 *
 * [51] N-Queens
 */

// @lc code=start

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> chessboardLists = new ArrayList<List<String>>();
        backtrack(chessboardLists, new ArrayList<String>(), new ArrayList<Integer>(), n);
        
        return chessboardLists;
    }

    private void backtrack(List<List<String>> chessboardLists, List<String> chessboardList, List<Integer> leftPos, int n){
        if( chessboardList.size() == n){
            chessboardLists.add(new ArrayList<>(chessboardList));
            return;
        }
        for(int i = 0; i < n; i++){
            if(leftPos.contains(i)) continue;
            StringBuilder sb = new StringBuilder();
            for(int j = 0; j < n; j++){
                if(j == i) sb.append('Q');
                else sb.append('.');
            }
            chessboardList.add(sb.toString());
            leftPos.add(i);
            if(check(chessboardList)){
                backtrack(chessboardLists, chessboardList, leftPos, n);
            }
            chessboardList.remove(chessboardList.size() - 1);
            leftPos.remove(leftPos.size() - 1);
        }
    }

    private boolean check(List<String> chessboardList){
        int row = chessboardList.size() - 1;
        int col = chessboardList.get(row).indexOf('Q');
        for(int i = 0; i < row; i++){
            int c = chessboardList.get(i).indexOf('Q');
            if(c == col || Math.abs(c - col) == row - i) return false;
        }
        return true;
    }
}
// @lc code=end

