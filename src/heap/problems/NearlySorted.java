package heap.problems;

//Nearly Sorted

import java.util.PriorityQueue;

/*
Given an array arr[], where each element is at most k away from its target position,
you need to sort the array optimally.
Note: You need to change the given array arr[] in place.

Input: arr[] = [6, 5, 3, 2, 8, 10, 9], k = 3
Output: [2, 3, 5, 6, 8, 9, 10]
Explanation: The sorted array will be 2 3 5 6 8 9 10

Input: arr[]= [1, 4, 5, 2, 3, 6, 7, 8, 9, 10], k = 2
Output: [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
Explanation: The sorted array will be 1 2 3 4 5 6 7 8 9 10
* */
public class NearlySorted {

    public static void nearlySorted(int[] arr, int k) {

        int n = arr.length;

        //min heap
        PriorityQueue<Integer> queue = new PriorityQueue<>();

        //push k elements in queue
        for(int i=0; i<k; i++)
            queue.add(arr[i]);

        int i;
        for(i = k; i < n; i++){
            queue.add(arr[i]);  // add minimum element at (i-k) index
            arr[i-k] = queue.poll(); // size > k , hence pop from heap
        }

        // put remaining elements in array
        while(!queue.isEmpty()){
            arr[i-k] = queue.poll();
            i++;
        }
    }

    public static void main(String[] args) {

        int [] arr = {1, 4, 5, 2, 3, 6, 7, 8, 9, 10};

        int k = 2;

        nearlySorted(arr, k);

        for(int x: arr){
            System.out.print(x+" ");
        }
    }
}
