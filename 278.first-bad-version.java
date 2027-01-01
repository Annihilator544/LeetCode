/*
 * @lc app=leetcode id=278 lang=java
 *
 * [278] First Bad Version
 */

// @lc code=start
/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int high = n;
        int low = 0;
        while(high >= low){
            int mid = low + (high - low) / 2;
            boolean isBad = isBadVersion(mid);
            if(isBad)
                high = mid - 1;
            else
                low = mid + 1;
        }
        return high + 1;
    }
}
// @lc code=end

