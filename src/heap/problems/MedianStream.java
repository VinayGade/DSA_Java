package heap.problems;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

/*
Find median in a stream

Given a data stream arr[] where integers are read sequentially,
the task is to determine the median of the elements encountered so far after each new integer is read.

There are two cases for median on the basis of data set size.

1. If the data set has an odd number then the middle one will be consider as median.
2. If the data set has an even number then there is no distinct middle value and
the median will be the arithmetic mean of the two middle values.

Input:  arr[] = [5, 15, 1, 3, 2, 8]
Output: [5.0, 10.0, 5.0, 4.0, 3.0, 4.0]
Explanation:
After reading 1st element of stream – 5 -> median = 5.0
After reading 2nd element of stream – 5, 15 -> median = (5+15)/2 = 10.0
After reading 3rd element of stream – 5, 15, 1 -> median = 5.0
After reading 4th element of stream – 5, 15, 1, 3 ->  median = (3+5)/2 = 4.0
After reading 5th element of stream – 5, 15, 1, 3, 2 -> median = 3.0
After reading 6th element of stream – 5, 15, 1, 3, 2, 8 ->  median = (3+5)/2 = 4.0

Input: arr[] = [2, 2, 2, 2]
Output: [2.0, 2.0, 2.0, 2.0]
Explanation:
After reading 1st element of stream – 2 -> median = 2.0
After reading 2nd element of stream – 2, 2 -> median = (2+2)/2 = 2.0
After reading 3rd element of stream – 2, 2, 2 -> median = 2.0
After reading 4th element of stream – 2, 2, 2, 2 ->  median = (2+2)/2 = 2.0
*/

public class MedianStream {

    static List<Double> findMedians(int[] arr) {

        // Max heap for smaller half
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        // Min heap for larger half
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        List<Double> medians = new ArrayList<>();

        for(int num: arr){
            // Step 1: Insert into maxHeap first
            if (maxHeap.isEmpty() || num <= maxHeap.peek()) {
                maxHeap.offer(num);
            } else {
                minHeap.offer(num);
            }

            // Step 2: Balance heaps
            if (maxHeap.size() > minHeap.size() + 1) {
                minHeap.offer(maxHeap.poll());
            } else if (minHeap.size() > maxHeap.size()) {
                maxHeap.offer(minHeap.poll());
            }

            // step 3: Find median
            if(maxHeap.size() == minHeap.size()){
                double median = (maxHeap.peek() + minHeap.peek()) / 2.0;
                medians.add(median);
            }
            else{
                medians.add((double) maxHeap.peek());
            }
        }
        return medians;
    }

    public static void main(String[] args) {

        int[] arr = {5, 15, 1, 3, 2, 8};
        List<Double> medians = findMedians(arr);
        for(double x: medians){
            System.out.print(x+" ");
        }
    }
}
