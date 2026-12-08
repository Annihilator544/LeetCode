/*
 * @lc app=leetcode id=2256 lang=java
 *
 * [2256] Minimum Average Difference
 */

// @lc code=start
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n];
        long totalSum = 0;
        for (int i = 0; i < n; i++) {
            totalSum += nums[i];
            prefix[i] = totalSum;
        }

        long minDiff = Long.MAX_VALUE;
        int minIndex = 0;
        for (int i = 0; i < n; i++) {
            long leftAvg = prefix[i] / (i + 1);
            long rightAvg = (i == n - 1) ? 0 : (totalSum - prefix[i]) / (n - i - 1);
            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < minDiff) {
                minDiff = diff;
                minIndex = i;
            }
        }
        return minIndex;
    }
}
// @lc code=end
