/*
 * @lc app=leetcode id=2295 lang=java
 *
 * [2295] Replace Elements in an Array
 */

// @lc code=start

import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> hash = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            hash.put(nums[i],i);
        }
        for (int i = 0; i< operations.length ; i++ ){
            int j = hash.get(operations[i][0]);
            nums[j] = operations[i][1];
            hash.remove(operations[i][0]);
            hash.put(operations[i][1],j);
        }
        return nums;
    }
}
// @lc code=end

