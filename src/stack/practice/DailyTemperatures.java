package stack.practice;

/*
LeetCode 739. Daily Temperatures

Given an array of integers temperatures represents the daily temperatures,
return an array answer such that answer[i] is the number of days you have to wait
after the ith day to get a warmer temperature.
If there is no future day for which this is possible, keep answer[i] == 0 instead.


Example 1:

Input: temperatures = [73,74,75,71,69,72,76,73]
Output: [1,1,4,2,1,1,0,0]
Example 2:

Input: temperatures = [30,40,50,60]
Output: [1,1,1,0]
Example 3:

Input: temperatures = [30,60,90]
Output: [1,1,0]
* */

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

public class DailyTemperatures {

    // Monotonic Stack
    public static int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> st = new Stack<>();
        int n = temperatures.length;
        int[] ans = new int[n];

        for(int i = n - 1; i >= 0; i--) {

            // Popping all indices with a lower or equal temperature than the current index
            while(!st.isEmpty() && temperatures[i] >= temperatures[st.peek()]) {
                st.pop();
            }

            // If the stack still has elements, then the next warmer temperature exists!
            if(!st.isEmpty()) {
                ans[i] = st.peek() - i;
            }

            // Inserting current index in the stack: monotonicity is maintained!
            st.push(i);
        }

        return ans;
    }

    // Monotonic Decreasing Stack

    public int[] dailyTemperatures2(int[] temperatures) {
        int n = temperatures.length;
        int[] result = new int[n];
        // Using Deque as a stack for optimal performance
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            // While stack is not empty and current temperature is warmer
            // than temperature at the top index of stack
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int prevIndex = stack.pop();
                result[prevIndex] = i - prevIndex;
            }
            // Push current day index onto stack
            stack.push(i);
        }
        return result;
    }

    // Approach 2: Backward Pointer Jumping

    /*
    By traversing the array backwards (from right to left), we can avoid using an external stack.
     For any day i, if the next day i + 1 is not warmer, we don't need to check i + 2, i + 3, etc.,
     one by one.

Instead, we can jump forward directly using the already calculated values in result[i + 1].

If temperatures[i + 1] > temperatures[i], the wait time is simply 1.

If temperatures[i + 1] <= temperatures[i]:

Check result[i + 1].

If result[i + 1] == 0, there is no future warmer day at all, so result[i] = 0.

If result[i + 1] > 0, jump forward by result[i + 1] days and compare again until a warmer temperature is found or we hit a 0.
    * */

    public int[] dailyTemperatures_optimised(int[] temperatures) {
        int n = temperatures.length;
        int[] result = new int[n];

        // Traverse backwards from the second-to-last element
        for (int i = n - 2; i >= 0; i--) {
            int currentTemp = temperatures[i];
            int days = 1;

            // Jump forward using previous results
            while (days > 0 && temperatures[i + days] <= currentTemp) {
                if (result[i + days] == 0) {
                    // No warmer day exists further down the array
                    days = 0;
                } else {
                    // Jump to the next potential warmer day
                    days += result[i + days];
                }
            }

            result[i] = days;
        }

        return result;
    }

    // Approach 3: Array-Based Stack (Ultra-Fast for Competitive Programming)
    public int[] dailyTemperatures_array_stack(int[] temperatures) {
        int n = temperatures.length;
        int[] result = new int[n];
        int[] stack = new int[n];
        int top = -1; // Stack pointer

        for (int i = 0; i < n; i++) {
            while (top >= 0 && temperatures[i] > temperatures[stack[top]]) {
                int prevIndex = stack[top--];
                result[prevIndex] = i - prevIndex;
            }
            stack[++top] = i;
        }

        return result;
    }

    public static void main(String[] args) {
        int[] temperatures = {73,74,75,71,69,72,76,73};
        int[] result = dailyTemperatures(temperatures);
        for(int x: result){
            System.out.print(x+" ");
        }
    }
}
