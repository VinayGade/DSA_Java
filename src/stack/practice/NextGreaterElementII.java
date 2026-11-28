package stack.practice;

import java.util.Stack;

/*
LeetCode 503. Next Greater Element II

Given a circular integer array nums
(i.e., the next element of nums[nums.length - 1] is nums[0]),
return the next greater number for every element in nums.

The next greater number of a number x is
the first greater number to its traversing-order next in the array,
which means you could search circularly to find its next greater number.
If it doesn't exist, return -1 for this number.

Example 1:

Input: nums = [1,2,1]
Output: [2,-1,2]
Explanation: The first 1's next greater number is 2;
The number 2 can't find next greater number.
The second 1's next greater number needs to search circularly, which is also 2.

Example 2:

Input: nums = [1,2,3,4,3]
Output: [2,3,4,-1,4]
* */

public class NextGreaterElementII {

    //Naive approach: using duplicates array:

    public static int[] findNextGreaterElements(int[] numbers) {

        int n = numbers.length;

        int[] nextGreater = new int[n];
        int[] duplicates = new int[n*2];

        int w = n; // window size

        nextGreater[0] = -1;

        // find next greater for first element
        for(int i=1; i<n; i++){
            if(numbers[i] > numbers[0]){
                nextGreater[0] = numbers[i];
                break;
            }
        }

        //System.out.println("Duplicate array:");
        //copy all elements from original array to duplicates twice
        for(int u=0; u<n; u++){
            duplicates[u] = numbers[u];
            //System.out.print(duplicates[u]+" ");
        }
        for(int v=n; v<duplicates.length; v++){
            duplicates[v] = duplicates[v-n];
            //System.out.print(duplicates[v]+" ");
        }

        //System.out.print("...");

        int j = 1;
        int left = j+1;
        int right = w;  // winodw size = right - left = n-1
        while(j < n){
            nextGreater[j] = -1;
            left = j + 1;
            while(left <= right){
                if(duplicates[left] > numbers[j]){
                    nextGreater[j] = duplicates[left];
                    break;
                }
                left++;
            }
            right++;
            j++;
        }
        return nextGreater;
    }

    public static int[] nextGreaterElements(int[] arr) {

        int n = arr.length;
        int[] result = new int[n];
        Stack<Integer> stack = new Stack<>();

        for(int i = (n*2-1); i>=0; i--){
            while(!stack.isEmpty() && stack.peek() <= arr[i%n]){
                stack.pop();
            }
            if(i < n){  
                if(stack.isEmpty()){
                    result[i] = -1;
                }else{
                    result[i] = stack.peek();
                }
            }
            stack.push(arr[i%n]);
        }
        return result;
    }

    public static void main(String[] args) {

        int[] arr = {1,2,3,4,3};

        int[] result = nextGreaterElements(arr);

        for(int x: result){
            System.out.print(x+" ");
        }
    }
}
