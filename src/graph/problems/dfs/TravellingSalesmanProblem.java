package graph.problems.dfs;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/*

Travelling Salesman Problem :

Given a 2d matrix cost[][] of size n where cost[i][j] denotes
 the cost of moving from city i to city j.
 Your task is to complete a tour from city 0 (0-based index) to all other cities
 such that you visit each city exactly once and then at the end come back to city 0
 at minimum cost.
 Input: cost[][] = [[0, 1000, 5000], [5000, 0, 1000], [1000, 5000, 0]]
 Output: 3000 Explanation: We can visit 0->1->2->0 and cost = 1000 + 1000 + 1000 = 3000.
 Constraints:
 1 ≤ cost.size() ≤ 15
 0 ≤ cost[i][j] ≤ 10^4.

 Input: cost[][] = [[0, 1000, 5000],
                [5000, 0, 1000],
                [1000, 5000, 0]]
Output: 3000
Explanation: We can visit 0->1->2->0 and cost = 1000 + 1000 + 1000 = 3000

* */

public class TravellingSalesmanProblem {

    //memoization map
    Map<String, Integer> map = new HashMap<>();

    public int findMinimumDistance(int[][] cost) {

        int n = cost.length;

        boolean[] visited = new boolean[n];
        visited[0] = true;

        return dfs(0, map, cost, visited);
    }

    int dfs(int city, Map<String, Integer> map,  int[][] cost, boolean[] visited){

        int n = cost.length;

        // base: all visited → return edge back to 0
        if(allVisited(visited)){
            return cost[city][0];
        }

        // memoization map key = city index + visited status

        String key = city + Arrays.toString(visited);

        if(map.containsKey(key)){
            return map.get(key);
        }

        int distance = Integer.MAX_VALUE;

        // visit all unvisited cities
        for(int next = 0; next < n; next++){
            if(!visited[next]){
                visited[next] = true;
                int newCost = cost[city][next] +
                        dfs(next, map, cost, visited);

                distance = Math.min(distance, newCost);
                visited[next] = false; // backtrack
            }
        }

        map.put(key, distance);
        return distance;
    }

    boolean allVisited(boolean[] visited){
        for(boolean visit: visited){
            if(!visit){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        TravellingSalesmanProblem tsp = new TravellingSalesmanProblem();

        int cost[][] = {{0, 1000, 5000},
                {5000, 0, 1000},
                {1000, 5000, 0}};

        int minCost = tsp.findMinimumDistance(cost); //3000

        System.out.print("minimum cost = "+minCost);
        //Explanation: We can visit 0->1->2->0 and cost = 1000 + 1000 + 1000 = 3000
    }

    // Approach 2: Dynamic Programming
    public int tsp(int[][] cost) {

        int n = cost.length;
        if (n == 0) return 0;
        if (n == 1) return 0; // start and end at city 0, no travel

        int FULL = (1 << n);
        int INF = Integer.MAX_VALUE / 4; // avoid overflow when adding

        // dp[mask][i] = minimum cost to visit set 'mask' and finish at city i.
        int[][] dp = new int[FULL][n];
        for (int m = 0; m < FULL; m++) {
            for (int i = 0; i < n; i++) dp[m][i] = INF;
        }
        // start at city 0, mask with only city 0 visited
        dp[1 << 0][0] = 0;

        // iterate over masks
        for (int mask = 0; mask < FULL; mask++) {
            // we only consider masks that include city 0 (we always start from 0)
            if ((mask & 1) == 0) continue;

            for (int u = 0; u < n; u++) {
                if ((mask & (1 << u)) == 0) continue; // u not in mask
                int cur = dp[mask][u];
                if (cur == INF) continue;

                // try to go to every city v not yet in mask
                for (int v = 0; v < n; v++) {
                    if ((mask & (1 << v)) != 0) continue; // already visited
                    int nextMask = mask | (1 << v);
                    int cand = cur + cost[u][v];
                    if (cand < dp[nextMask][v]) dp[nextMask][v] = cand;
                }
            }
        }
        // close the tour: return to city 0
        int ans = INF;
        int fullMask = FULL - 1;
        for (int u = 0; u < n; u++) {
            if (dp[fullMask][u] == INF) continue;
            int total = dp[fullMask][u] + cost[u][0];
            if (total < ans) ans = total;
        }
        return ans;
    }
}
