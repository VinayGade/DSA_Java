package heap.problems;

import java.util.List;
import java.util.PriorityQueue;

// Chef Finds KthLargest Element

/*

Chef is responsible for maintaining a dynamic list of values (such as test scores,
rankings, or performance metrics).
As new values continue to stream in, Chef needs to efficiently determine the current
k-th largest value at any given moment.
This allows Chef to constantly track thresholds—such as admission cut-offs, ranking limits,
or qualification marks—in real time.

Chef wants to build a system that:

1. Initializes with an initial list of values.
2. Stores a position k meaning Chef always wants to know the k-th largest value so far.
3. Allows adding new values dynamically.
4. After each addition, returns the updated k-th largest value among all values seen so far.

Your task is to help Chef implement such a tracker using an efficient data structure.

input:

1
["KthLargest", "add", "add", "add", "add"]
[[4, [1 2 3 4 5 6 7 8]], [9], [10], [11], [12]]

output:

None 6 7 8 9

Explanation:

Initial stream: [1,2,3,4,5,6,7,8], k=4; 4th largest is 5.
Add 9: stream becomes [1..9], 4th largest is 6.
Add 10: stream [1..10], 4th largest is 7.
Add 11: stream [1..11], 4th largest is 8.
Add 12: stream [1..12], 4th largest remains 9.
* */

public class KthLargest {

    private int K;

    // queue of top k elements
    private PriorityQueue<Integer> minHeap;

    public KthLargest(int k, List<Integer> nums) {

        this.K = k;
        minHeap = new PriorityQueue<>();

        for(int x: nums){
            if(minHeap.size() < K){
                minHeap.offer(x);
            }
            else if(x > minHeap.peek()){
                minHeap.offer(x);
                if(minHeap.size() > K){
                    minHeap.poll();
                }
            }
        }
    }

    public int add(int val) {

        if(minHeap.size() < K){
            minHeap.offer(val);
        }
        else if(val > minHeap.peek()){

            // larger element found

            minHeap.offer(val);
            minHeap.poll();
        }
        return minHeap.peek();
    }
}
