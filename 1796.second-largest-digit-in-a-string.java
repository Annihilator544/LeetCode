/*
 * @lc app=leetcode id=1796 lang=java
 *
 * [1796] Second Largest Digit in a String
 */

// @lc code=start
class Solution {
    public int secondHighest(String s) {
        int firstHighest = -1;
        int secondHighest = -1;
        for(char x: s.toCharArray()){
            if(Character.isDigit(x)){
                int digit = x - '0';
                if(digit > firstHighest){
                    secondHighest = firstHighest;
                    firstHighest = digit;
                }
                else if( digit > secondHighest && digit != firstHighest){
                    secondHighest = digit;
                }
            }
        }
        return secondHighest;
    }
}
// @lc code=end

