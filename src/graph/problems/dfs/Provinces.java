package graph.problems.dfs;

// LC 547. Number of Provinces

/*
There are n cities. Some of them are connected, while some are not.
If city a is connected directly with city b, and city b is connected directly with city c,
 then city a is connected indirectly with city c.

 A province is a group of directly or indirectly connected cities and no other cities outside of the group.

 You are given an n x n matrix isConnected where isConnected[i][j] = 1 if the ith city
 and the jth city are directly connected, and isConnected[i][j] = 0 otherwise.

 Return the total number of provinces.

 Input: isConnected = [[1,1,0],[1,1,0],[0,0,1]]
Output: 2

Input: isConnected = [[1,0,0],[0,1,0],[0,0,1]]
Output: 3
* */
public class Provinces {

    public static int findCircleNum(int[][] matrix) {
        int n = matrix.length;
        boolean[] visited = new boolean[n];

        int count = 0;

        for(int i=0; i<n; i++){
            if(!visited[i]){
                count++;
                dfs(matrix, i, visited);
            }
        }
        return count;
    }

    static void dfs(int[][] matrix, int i, boolean[] visited){
        for(int j=0; j < matrix[i].length; j++){
            if(!visited[j] && matrix[i][j] != 0){
                visited[j] = true;
                dfs(matrix, j, visited);
            }
        }
    }

    public static void main(String[] args) {

        int[][] graph = {{1,1,0},{1,1,0},{0,0,1}};

        int provinces_count = findCircleNum(graph);

        System.out.print(provinces_count);
    }
}
