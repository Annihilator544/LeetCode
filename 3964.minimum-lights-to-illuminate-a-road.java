/*
 * @lc app=leetcode id=3964 lang=java
 *
 * [3964] Minimum Lights to Illuminate a Road
 */

// @lc code=start

import java.util.Arrays;

class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int [] illuminated = new int[n+1];
        Arrays.fill(illuminated,0);
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if(v > 0){
                int min = Math.max(0, i - v);
                int max = Math.min(n - 1, i + v);
                illuminated[min]++;
                illuminated[max+1]--;
            }
        }
        int bulbs = 0;
        int length = 0;
        int count = 0;
        for(int i = 0 ; i < n ; i++){
            count += illuminated[i];
            if(count==0) length ++;
            else{
                bulbs+=(length+2)/3;
                length=0;
            }
        }
        bulbs+=(length+2)/3;
        return bulbs;
    }
}
// @lc code=end

