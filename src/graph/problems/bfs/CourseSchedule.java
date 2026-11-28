package graph.problems.bfs;

/*
LeetCode 207: Course Schedule

There are a total of numCourses courses you have to take, labeled from 0 to numCourses - 1.
You are given an array prerequisites where prerequisites[i] = [ai, bi] indicates that
you must take course bi first if you want to take course ai.

For example, the pair [0, 1], indicates that to take course 0 you have to first take course 1.

Return true if you can finish all courses. Otherwise, return false.

Example 1:

Input: numCourses = 2, prerequisites = [[1,0]]
Output: true
Explanation: There are a total of 2 courses to take.
To take course 1 you should have finished course 0. So it is possible.
Example 2:

Input: numCourses = 2, prerequisites = [[1,0],[0,1]]
Output: false
Explanation: There are a total of 2 courses to take.
To take course 1 you should have finished course 0, and to take course 0 you should
also have finished course 1. So it is impossible.

* */



import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class CourseSchedule {

    static boolean canFinishCourse(int n, int[][] prerequisites){

        /*
         n = numCourses
         prerequisites = dependencies
        * */

        // Step 1. Generate adjacency list graph

        List<List<Integer>> graph = new ArrayList<>();

        int[] inDegree = new int[n];
        for(int i=0; i<n; i++){
            graph.add(new ArrayList<>());
        }

        // Step 2. Generate prerequisites map (array)

        for(int[] prerequisite: prerequisites){
            graph.get(prerequisite[1]).add(prerequisite[0]);
            inDegree[prerequisite[0]]++;
        }

        // Step 3. Generate BFS Queue

        //  BFS Queue contains only those nodes whose indegree == 0

        Queue<Integer> queue = new LinkedList<>();

        for(int i=0; i<n; i++){
            if(inDegree[i] == 0){
                queue.offer(i);
            }
        }

        // Step 4. BFS: Topological sort

        int count = 0;

        while(!queue.isEmpty()){

            int current = queue.poll();  // populate nodes from queue 1 by 1
            count++;

            List<Integer> adjacent = graph.get(current);

            for(int next: adjacent){

                // for each node look at its neighbours
                inDegree[next]--;

                if(inDegree[next] == 0){

                    // since node is having no dependency
                    // add it to the queue

                    queue.offer(next);
                }
            }
        }

        return count == n;
    }

    public static void main(String[] args) {

        int numCourses = 10;

        int[][] prerequisites = {{1,4}, {9,4}, {4,5}, {5,8}, {2,3}, {3,8}, {7,3}, {4,3}};

        boolean result = canFinishCourse(numCourses, prerequisites);

        System.out.print(result);
    }
}
