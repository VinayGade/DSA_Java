package stack.practice;

// LeetCode 3834. Merge Adjacent Equal Elements

/*

You are given an integer array nums.
You must repeatedly apply the following merge operation
 until no more changes can be made:

If any two adjacent elements are equal, choose the leftmost such adjacent pair
in the current array and replace them with a single element equal to their sum.

After each merge operation, the array size decreases by 1.
Repeat the process on the updated array until no more changes can be made.

Return the final array after all possible merge operations.

Example 1:

Input: nums = [3,1,1,2]

Output: [3,4]

Explanation:

The middle two elements are equal and merged into 1 + 1 = 2, resulting in [3, 2, 2].
The last two elements are equal and merged into 2 + 2 = 4, resulting in [3, 4].
No adjacent equal elements remain. Thus, the answer is [3, 4].
Example 2:

Input: nums = [2,2,4]

Output: [8]

Explanation:

The first two elements are equal and merged into 2 + 2 = 4, resulting in [4, 4].
The first two elements are equal and merged into 4 + 4 = 8, resulting in [8].
Example 3:

Input: nums = [3,7,5]

Output: [3,7,5]

Explanation:

There are no adjacent equal elements in the array, so no operations are performed.
* */

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

public class MergeAdjacentEqualElements {

    // Appraoch 1: LinkedList  ... efficient
    static List<Long> mergeAdjacent(int[] nums) {
        // Use a LinkedList to easily look at and remove from the end
        LinkedList<Long> stack = new LinkedList<>();

        for (int num : nums) {
            long current = num;

            // Cascade merge: check if the current value matches the top of the stack
            while (!stack.isEmpty() && stack.getLast() == current) {
                // Remove the matching adjacent element
                stack.removeLast();
                // Combine them
                current = current + current;
            }

            // Push the final merged (or unmerged) value onto the stack
            stack.addLast(current);
        }

        return new ArrayList<>(stack);
    }

    // Appraoch 2 : Stack
    public List<Long> mergeAdjacentElements(int[] nums) {
        Stack<Long> stack = new Stack<>();

        for (int num : nums) {
            long current = num;

            // Keep merging as long as the stack is not empty
            // and the top element equals our current value
            while (!stack.isEmpty() && stack.peek() == current) {
                stack.pop();
                current = current * 2;
            }

            // Push the final merged value onto the stack
            stack.push(current);
        }

        // Convert the stack to the required List return type
        return new ArrayList<>(stack);
    }

    // incorrect logic
    /*
    public List<Long> mergeAdjacent(int[] arr) {

        int n = arr.length;
        List<Long> result = new ArrayList<>();

        boolean repeated = true;

        int i = 0;
        int j = i+1;

        while(j < n){
            if(arr[i] == arr[j]){
                result.add((long) arr[i] * 2);
            }else if(result.get(result.size()-1) == arr[j]){
                result.remove(result.size()-1);
                result.add((long) arr[j] * 2);
            }else{
                result.add((long) arr[i]);
            }
            i++;
            j++;
        }
        return result;
    }*/

    public static void main(String[] args) {

        int[] arr = {2,2,4};

        List<Long> merged = mergeAdjacent(arr);

        for(long x: merged){
            System.out.print(x+" ");
        }
    }
}
