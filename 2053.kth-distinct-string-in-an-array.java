/*
 * @lc app=leetcode id=2053 lang=java
 *
 * [2053] Kth Distinct String in an Array
 */

// @lc code=start

import java.util.Map;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> countMap = new java.util.HashMap<>();
        for (String s : arr) {
            countMap.put(s, countMap.getOrDefault(s, 0) + 1);
        }
        for (String s : arr) {
            if (countMap.get(s) == 1) {
                k--;
                if (k == 0) return s;
            }
        }
        return "";
    }
}
// @lc code=end

