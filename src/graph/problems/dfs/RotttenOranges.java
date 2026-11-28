package graph.problems.dfs;

/*
LeetCode 994. Rotting Oranges

You are given an m x n grid where each cell can have one of three values:

0 representing an empty cell,
1 representing a fresh orange, or
2 representing a rotten orange.
Every minute, any fresh orange that is 4-directionally adjacent to a rotten orange becomes rotten.

Return the minimum number of minutes that must elapse until no cell has a fresh orange.
If this is impossible, return -1.

Input: grid = [[2,1,1],[1,1,0],[0,1,1]]
Output: 4

Example 2:

Input: grid = [[2,1,1],[0,1,1],[1,0,1]]
Output: -1
Explanation: The orange in the bottom left corner (row 2, column 0) is never rotten,
because rotting only happens 4-directionally.

Example 3:

Input: grid = [[0,2]]
Output: 0
* */

import java.util.Arrays;

public class RotttenOranges {

    static int rotOranges(int[][] grid){

        if(grid == null || grid.length == 0)
            return -1;

        int rows = grid.length;
        int cols = grid[0].length;

        int[][] time = new int[rows][cols];

        for(int i=0; i<rows; i++){
            Arrays.fill(time[i], Integer.MAX_VALUE);
        }

        for(int i=0; i < rows; i++) {
            for(int j=0; j < cols; j++) {
                if(grid[i][j] == 2){
                    dfs(grid, time, i, j, 0);
                }
            }
        }

        int timeRequired = 0;
        for(int i=0; i<rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 1) {
                    if(time[i][j] == Integer.MAX_VALUE)
                        return -1;

                    timeRequired = Math.max(timeRequired, time[i][j]);
                }
            }
        }

        return timeRequired;
    }

    static void dfs(int[][] grid, int[][] time, int i, int j, int currentTime){

        if(i < 0 || j < 0 || i >= grid.length || j >= grid[0].length ||
            grid[i][j] == 0 || currentTime >= time[i][j])
                return;

        time[i][j] = currentTime;
        dfs(grid, time, i-1, j, currentTime+1);
        dfs(grid, time, i+1, j, currentTime+1);
        dfs(grid, time, i, j+1, currentTime+1);
        dfs(grid, time, i, j-1, currentTime+1);
    }

    public static void main(String[] args) {
        int[][] grid = {
                {2,1,1},
                {0,1,1},
                {1,0,1}
        };

        int rotten = rotOranges(grid);

        System.out.println(rotten);
    }
}
