package heap.problems;

// Minimum Cost of ropes

/*
Given an array, arr[] of rope lengths,
connect all ropes into a single rope with the minimum total cost.
The cost to connect two ropes is the sum of their lengths.

Examples:

Input: arr[] = [4, 3, 2, 6]
Output: 29
Explanation: First connect 2 and 3 to get [4, 5, 6] with a cost of 5,
then connect 4 and 5 to get [9, 6] with a cost of 9, and
finally connect 9 and 6 to get one rope with a cost of 15,
giving a total minimum cost of 29. Any other order,
such as connecting 4 and 6 first, results in a higher total cost of 38.

Input: arr[] = [4, 2, 7, 6, 9]
Output: 62
Explanation: First, connect ropes 4 and 2, which makes the array [6, 7, 6, 9].
Cost of this operation 4 + 2 = 6. Next, add ropes 6 and 6, which results in [12, 7, 9].
 Cost of this operation 6 + 6 = 12. Then, add 7 and 9, which makes the array [12,16].
 Cost of this operation 7 + 9 = 16. And finally,
 add these two which gives [28]. Hence, the total cost is 6 + 12 + 16 + 28 = 62.

Input: arr[] = [10]
Output: 0
Explanation: Since there is only one rope, no connections are needed, so the cost is 0.
* */

import java.util.PriorityQueue;

public class MinimumCostOfRopes {

    // Approach 1:
    public static int minCost(int[] arr) {

        if(arr.length <= 1){
            return 0;
        }

        int totalCost = 0;
        PriorityQueue<Integer> costs = new PriorityQueue<>(); // MaxHeap

        for(int rope: arr){
            costs.offer(rope);
        }

        while(costs.size() > 1){
            int cost1 = costs.poll();
            int cost2 = costs.poll();

            costs.offer(cost1 + cost2);
            totalCost = totalCost + cost1 + cost2;
        }

        return totalCost;
    }

    // Approach 2:
    public static int minimumCost(int[] arr) {

        // cost to connect 2 ropes = sum of their lengths

        int n = arr.length;

        if(n <= 1)
            return 0;

        PriorityQueue<Integer> ropes = new PriorityQueue<>();

        int totalCost = 0;
        int[] costs = new int[n-1];

        for(int x: arr){
            ropes.add(x);
        }

        int i=0;
        while(!ropes.isEmpty() && n>1){

            int first = ropes.poll();
            int second = ropes.poll();

            int rope = first + second;

            costs[i] = rope;
            ropes.add(rope);
            i++;
            n--;
        }

        for(int cost: costs){
            totalCost += cost;
        }

        return totalCost;
    }

    public static void main(String[] args) {

        int[] arr = {4, 2, 7, 6, 9};
        int minimumCost = minCost(arr);

        System.out.println("\n Ropes Costs: ");
        for(int c: arr){
            System.out.print(c+" ");
        }
        System.out.println("total minimum cost = "+minimumCost);

        int[] array = {4, 3, 2, 6};
        int minimumTotalCost = minimumCost(array);

        System.out.println("\n Ropes Costs: ");
        for(int c: arr){
            System.out.print(c+" ");
        }
        System.out.println("total minimum cost = "+minimumCost);
    }
}
