/*
 * @lc app=leetcode id=2086 lang=java
 *
 * [2086] Minimum Number of Food Buckets to Feed the Hamsters
 */

// @lc code=start
class Solution {
    public int minimumBuckets(String hamsters) {
        if (("H" + hamsters + "H").contains("HHH"))
            return -1;
        int n = hamsters.length();
        int count = n - hamsters.replace("H", "").length();
        int pairs = (n - hamsters.replace("H.H", "").length()) / 3;
        return count - pairs;
    }
}
// @lc code=end

