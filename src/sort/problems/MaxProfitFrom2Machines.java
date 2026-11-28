package sort.problems;

// Max Profit from Two Machines

/*
Given two machines, Machine A and Machine B, and a set of n tasks.
The profit earned for performing each task is given in two arrays a[] and b[]
such that if Machine A performs the i-th task,
the profit is a[i], and if Machine B performs it, the profit is b[i].

Machine A can process at most x tasks, and Machine B can process at most y tasks.
 It is guaranteed that x + y ≥ n, so all tasks can be assigned.
 Return the maximum possible profit after assigning each task to either Machine A or Machine B.


 Input: x = 3, y = 3, a[] = [1, 2, 3, 4, 5], b[] = [5, 4, 3, 2, 1]
Output: 21
Explanation: Machine A performs tasks with indices [2, 3, 4], and
Machine B performs the rest [0, 1], giving profits (3 + 4 + 5) + (5 + 4) = 21.

Input: x = 4, y = 4, a[] = [1, 4, 3, 2, 7, 5, 9, 6], b[] = [1, 2, 3, 6, 5, 4, 9, 8]
Output: 43
Explanation: Machine A performs tasks with indices [1, 4, 5, 6], and
Machine B performs the rest [0, 2, 3, 7],
giving profits (4 + 7 + 5 + 9) + (1 + 3 + 6 + 8) = 43.

 Input: x = 3, y = 4, a[] = [8, 7, 15, 19, 16, 16, 18], b[] = [1, 7, 15, 11, 12, 31, 9]
Output: 110
Explanation: Machine A performs tasks with indices [0, 3, 6], and
Machine B performs the rest [1, 2, 4, 5],
 giving profits (8 + 19 + 18) + (7 + 15 + 12 + 31) = 110.

* */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MaxProfitFrom2Machines {

    public static int maxProfit(int x, int y, int[] a, int[] b) {

        int n = a.length;   // a.length == b.length
        Integer[] indices = new Integer[n];

        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        // Sort indices based on the advantage of A over B (a[i] - b[i])
        // Descending order: highest advantage for A first
        Arrays.sort(indices, (i, j) -> Math.abs(b[j] - a[j]) - Math.abs(b[i] - a[i]));

        long totalProfit = 0;

        for (int i : indices) {
            // If A still has capacity AND (A is better than B OR B is full)
            // Note: Because we sorted by A's advantage, we just need to check
            // if we still have 'x' slots and if we MUST take it for B.

            // Refined Greedy: Since it's sorted by a[i] - b[i],
            // the first elements are the "most A-friendly".
            if ((a[i] > b[i] && x > 0) || y == 0) {
                totalProfit += a[i];
                x--;
            } else {
                totalProfit += b[i];
                y--;
            }
        }
        return (int) totalProfit;
    }

    public static void main(String[] args) {

        int x = 3;
        int y = 4;
        int[] a = {8, 7, 15, 19, 16, 16, 18};
        int[] b = {1, 7, 15, 11, 12, 31, 9};

        int profit = maxProfit(x, y, a, b);

        System.out.println("profit = " + profit);

        // Test Case 2
        int x2 = 3, y2 = 3;
        int[] a2 = {1, 2, 3, 4, 5};
        int[] b2 = {5, 4, 3, 2, 1};
        System.out.println("Output: " + calculateMaxProfit(x2, y2, a2, b2)); // Expected: 21
    }

    // Approach 2: Clean Code

    /**
     * Represents a single task with its potential profits.
     */
    private static class Task {
        int profitA;
        int profitB;
        int diff;

        Task(int profitA, int profitB) {
            this.profitA = profitA;
            this.profitB = profitB;
            // The relative advantage of Machine A over Machine B
            this.diff = profitA - profitB;
        }
    }

    public static int calculateMaxProfit(int capacityA, int capacityB, int[] a, int[] b) {
        List<Task> tasks = mapToTasks(a, b);

        // Sort tasks by Machine A's advantage in descending order.
        // Tasks Machine A is best at come first; tasks Machine B is best at come last.
        tasks.sort(Comparator.comparingInt((Task t) -> t.diff).reversed());

        int totalProfit = 0;

        for (Task task : tasks) {
            if (shouldAssignToA(task, capacityA, capacityB)) {
                totalProfit += task.profitA;
                capacityA--;
            } else {
                totalProfit += task.profitB;
                capacityB--;
            }
        }

        return totalProfit;
    }

    private static boolean shouldAssignToA(Task task, int capacityA, int capacityB) {
        // Assign to A if A has space AND (A is more profitable OR B is full)
        if (capacityA > 0) {
            if (task.diff >= 0 || capacityB == 0) {
                return true;
            }
        }
        return false;
    }

    private static List<Task> mapToTasks(int[] a, int[] b) {
        List<Task> tasks = new ArrayList<>();
        for (int i = 0; i < a.length; i++) {
            tasks.add(new Task(a[i], b[i]));
        }
        return tasks;
    }
}
