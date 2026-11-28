package stack.practice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Stack;

// Previous Greater Element

/*
You are given an integer array arr[ ].
For every element in the array, your task is to determine its Previous Greater Element (PGE).

The Previous Greater Element (PGE) of an element x is the first element that appears to
the left of x in the array and is strictly greater than x.

Note: If no such element exists, assign -1 as the PGE for that position.

Input: arr[] = [10, 4, 2, 20, 40, 12, 30]
Output: [-1, 10, 4, -1, -1, 40, 40]
Explanation:
For 10, no elements on the left, so answer is -1.
For 4, previous greater element is 10.
For 2, previous greater element is 4.
For 20, no element on the left greater than 20, so answer is -1.
For 40, no element on the left greater than 40, so answer is -1.
For 12, previous greater element is 40.
For 30, previous greater element is 40.

Input: arr[] = [10, 20, 30, 40]
Output: [-1, -1, -1, -1]
Explanation: Each element of the array has no previous greater element.
* */

public class PreviousGreaterElement {

    static ArrayList<Integer> preGreaterEle(int[] arr) {

        int n = arr.length;

        ArrayList<Integer> result = new ArrayList<>();

        result.add(-1); // since arr[0] doesn't have any prev greater

        for(int i=1; i < n; i++){
            int prevGreater = findLargest(arr, i-1, arr[i]);
            result.add(prevGreater);
        }
        return result;
    }

    static int findLargest(int[] arr, int right, int key){

        while(right >= 0){
            if(arr[right] > key){
                return arr[right];
            }
            right--;
        }
        return -1;
    }

    public static void main(String[] args) {

        int[] arr = {10, 4, 2, 20, 40, 12, 30};

        ArrayList<Integer> previousGreater = preGreaterEle(arr);
    }


    static ArrayList<Integer> preGreaterElement(int[] arr) {
        int n = arr.length;

        // initialize all PGEs as -1
        ArrayList<Integer> result = new ArrayList<>(Collections.nCopies(n, -1));

        // stack to keep track of elements
        Stack<Integer> st = new Stack<>();

        // traverse the array from left to right
        for (int i = 0; i < n; i++) {

            // pop elements from stack which are <= current element
            while (!st.isEmpty() && st.peek() <= arr[i]) {
                st.pop();
            }

            // if stack is not empty, top element is PGE
            if (!st.isEmpty()) {
                result.set(i, st.peek());
            }

            // push current element onto stack
            st.push(arr[i]);
        }

        return result;
    }
}
