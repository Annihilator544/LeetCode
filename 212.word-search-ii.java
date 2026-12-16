/*
 * @lc app=leetcode id=212 lang=java
 *
 * [212] Word Search II
 */

// @lc code=start

import java.util.ArrayList;
import java.util.List;

class Solution {
    private class TrieNode {
        TrieNode[] children = new TrieNode[26];
        int nullChildren = 26;
        String word;
    }

    private void insertTrieNode(TrieNode root, String word) {
        TrieNode curr = root;
        for (char x : word.toCharArray()) {
            int index = x - 'a';
            if (curr.children[index] == null) {
                curr.children[index] = new TrieNode();
                curr.nullChildren -= 1;
            }
            curr = curr.children[index];
        }
        curr.word = word;
    }

    public List<String> findWords(char[][] board, String[] words) {
        TrieNode root = new TrieNode();
        List<String> ans = new ArrayList<String>();
        for (String x : words) {
            insertTrieNode(root, x);
        }
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                backtrack(root, board, i, j, ans);
            }
        }
        return ans;
    }

    public void backtrack(TrieNode root, char[][] board, int i, int j, List<String> ans) {
        TrieNode curr = root;
        if (i >= board.length || i < 0 || j < 0)
            return;
        if (j >= board[i].length)
            return;
        if(board[i][j] == '#') return;
        int index = board[i][j] - 'a';
        if (curr.children[index] == null)
            return;
        if (curr.children[index].word != null) {
            ans.add(curr.children[index].word);
            curr.children[index].word = null;
            if(curr.children[index].nullChildren == 26){
                return;
            }
        }
        char temp = board[i][j];
        board[i][j] = '#'; 
        curr = curr.children[index];
        backtrack(curr, board, i + 1, j, ans);
        backtrack(curr, board, i, j + 1, ans);
        backtrack(curr, board, i - 1, j, ans);
        backtrack(curr, board, i, j - 1, ans);
        board[i][j] = temp; 
    }
}
// @lc code=end
