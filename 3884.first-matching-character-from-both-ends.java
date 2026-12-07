/*
 * @lc app=leetcode id=3884 lang=java
 *
 * [3884] First Matching Character From Both Ends
 */

// @lc code=start
class Solution {
    public int firstMatchingIndex(String s) {
        int high = s.length() - 1;
        int low = 0;
        while (low <= high) {
            if (s.charAt(low) == s.charAt(high)) {
                return low;
            }
            low++;
            high--;
        }
        return -1;
    }
}
// @lc code=end

