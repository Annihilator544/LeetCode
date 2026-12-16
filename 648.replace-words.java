/*
 * @lc app=leetcode id=648 lang=java
 *
 * [648] Replace Words
 */

// @lc code=start

import java.util.List;

class Solution {
    public class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word;
    }
    public void InsertInTreeNode(TrieNode root, String word){
        TrieNode curr = root;
        for(char x : word.toCharArray()){
            int index = x - 'a';
            if(curr.children[index] == null){
                curr.children[index] = new TrieNode();
            }
            curr = curr.children[index];
        }
        curr.word = word;
    }
    public String MatchPrefix(TrieNode root, String word){
        TrieNode curr = root;
        for(char x : word.toCharArray()){
            int index = x - 'a';
            if(curr.word != null)
                return curr.word;
            if(curr.children[index] == null){
                return "";
            }
            curr = curr.children[index];
        }
        return "";
    }
    public String replaceWords(List<String> dictionary, String sentence) {
        TrieNode root = new TrieNode();
        for(String x: dictionary){
            InsertInTreeNode(root, x);
        }
        String [] words = sentence.split(" ");
        StringBuilder ans = new StringBuilder(sentence.length());
        for(int i = 0; i < words.length; i++){
            String s = MatchPrefix(root, words[i]);
            if(s != "")
                ans.append(s);
            else
                ans.append(words[i]);
            if(i<words.length - 1)
                ans.append(" ");
        }
        return ans.toString();
    }
}
// @lc code=end

