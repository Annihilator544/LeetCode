/*
 * @lc app=leetcode id=207 lang=java
 *
 * [207] Course Schedule
 */

// @lc code=start
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> dependentCourses = new ArrayList<>();
        for (int course = 0; course < numCourses; course++) {
            dependentCourses.add(new ArrayList<>());
        }

        int[] inDegree = new int[numCourses];
        for (int[] pair : prerequisites) {
            int course = pair[0];
            int prerequisite = pair[1];
            dependentCourses.get(prerequisite).add(course);
            inDegree[course]++;
        }

        Queue<Integer> readyCourses = new ArrayDeque<>();
        for (int course = 0; course < numCourses; course++) {
            if (inDegree[course] == 0) {
                readyCourses.offer(course);
            }
        }

        int completedCourses = 0;
        while (!readyCourses.isEmpty()) {
            int currentCourse = readyCourses.poll();
            completedCourses++;

            for (int nextCourse : dependentCourses.get(currentCourse)) {
                inDegree[nextCourse]--;
                if (inDegree[nextCourse] == 0) {
                    readyCourses.offer(nextCourse);
                }
            }
        }

        return completedCourses == numCourses;
    }
}
// @lc code=end

