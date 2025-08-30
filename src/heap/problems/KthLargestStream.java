package heap.problems;

import java.util.PriorityQueue;

//Kth largest element in a stream
/*
Given an input stream of n integers, find the kth largest element each time
when an new element is added to the stream.

Input:
k = 4, n = 6
arr[] = {1,2,3,4,5,6}

Output: -1 -1 -1 1 2 3
* */

public class KthLargestStream {

    // Function to print kth largest element for each element in the stream.
    public void kthLargest(int arr[], int n, int k) {

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int i = 0; i < n; i++) {
            // Add new element to the heap
            minHeap.offer(arr[i]);

            // If heap size exceeds k, remove the smallest
            if (minHeap.size() > k) {
                minHeap.poll();
            }

            // If we have less than k elements, kth largest doesn't exist
            if (minHeap.size() < k) {
                System.out.print(-1 + " ");
            } else {
                // The smallest in heap is kth largest in stream
                System.out.print(minHeap.peek() + " ");
            }
        }
    }

    public static void main(String[] args) {

        int k = 4, n = 6;
        int arr[] = {1, 2, 3, 4, 5, 6};
        new KthLargestStream().kthLargest(arr, n, k);
    }

}
