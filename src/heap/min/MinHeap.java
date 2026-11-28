package heap.min;

import java.util.*;

public class MinHeap {

    private final List<Integer> heap;

    public MinHeap() {
        this.heap = new ArrayList<>();
    }

    // Secondary constructor used to deep-copy heaps for non-destructive operations
    public MinHeap(MinHeap minHeap) {
        this.heap = new ArrayList<>(minHeap.heap);
    }

    // Parent calculation formula adjusted for 0-indexed structures
    private int parent(int i) {
        return (i - 1) / 2;
    }

    private int left(int i) {
        return 2 * i + 1;
    }

    private int right(int i) {
        return 2 * i + 2;
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    /*
    Pseudocode:
    MinHeap insertion:


    Class MinHeap:
    Public:
        heap: List of integers

        // Helper function to maintain the heap property by moving the element up
        Function heapifyUp(index):
            While index > 0:
                parentIndex = (index - 1) / 2
                If heap[index] < heap[parentIndex]:
                    Swap heap[index] with heap[parentIndex]
                    index = parentIndex
                Else:
                    Break

        // Function to insert a new element into the heap
        Function insert(value):
            Append value to heap
            Call heapifyUp(heap.size() - 1)
    * */

    // move element Up to keep in correct position
    void heapifyUp(int i) {
        while (i > 0) {
            int p = parent(i);
            if (heap.get(i) < heap.get(p)) {
                Collections.swap(heap, i, p);
                i = p;
            } else {
                break;
            }
        }
    }

    public void insert(int key) {
        heap.add(key);
        heapifyUp(heap.size() - 1);
    }

    public void heapifyDown(int i) {

        // similar to min-heapify(a, i)
        /*

        Min-Heap Deletion

        pseudocode:-

       Function HeapifyDown(index):
            leftChild = 2 * index + 1
            rightChild = 2 * index + 2
            smallest = index

            If leftChild < size and heap[leftChild] < heap[smallest]:
                smallest = leftChild

            If rightChild < size and heap[rightChild] < heap[smallest]:
                smallest = rightChild

            If smallest != index:
                Swap heap[index] with heap[smallest]
                HeapifyDown(smallest)  // Recursively heapify the affected subtree
        * */

        int n = heap.size();

        while (i < n) {

            /*
        'smallest' MUST be initialized inside the loop
         so it resets to the current index 'i' on every iteration
        * */

            int smallest = i;
            int l = left(i);
            int r = right(i);

            //int n = a.length;

            if (l < n && heap.get(l) < heap.get(smallest)) {
                smallest = l;
            }

            if (r < n && heap.get(r) < heap.get(smallest)) {
                smallest = r;
            }

            if (smallest != i) {
                Collections.swap(heap, i, smallest);
                i = smallest; // Proceed down the tree line
                //heapifyDown(smallest);
            } else
                break; // Element has reached its stable destination
        }
    }

    /*
    Min-Heap Deletion
    Function deleteMin():
        If heap is empty:
            Return an error (heap is empty)

        Swap heap[0] (root) with heap[size - 1] (last leaf)
        Remove the last element from the heap

        HeapifyDown(0)  // Start the heapify process from the root
    * */

    //Min-Heap Delete : extracts, removes, and returns the root minimum element

    public int extractMin() {  // extract Min + delete

        if (heap.isEmpty()) {
            throw new NoSuchElementException("Heap is empty!");
        }

        int minVal = heap.get(0);
        int n = heap.size();

        // Move the last element to the root position
        heap.set(0, heap.get(n - 1));

        // Actually remove the element out of the list to shrink the size
        heap.remove(n - 1);

        // Push down to restore min-heap constraint
        if (!heap.isEmpty()) {
            heapifyDown(0);
        }

        return minVal;
    }

    // Non-destructive method to locate the kth smallest element
    public int findKthSmallest(int k) {
        if (k <= 0 || k > heap.size()) {
            throw new IllegalArgumentException("k is out of valid bounds.");
        }

        // Clone the current heap using our copy constructor to avoid destroying it
        MinHeap tempHeap = new MinHeap(this);

        int result = -1;
        // Extract the minimum element k times
        for (int i = 0; i < k; i++) {
            result = tempHeap.extractMin();
        }

        return result;
    }

    //Print heap
    public void display() {
        System.out.println("\n Displaying Min Heap elements : \n");
        for (int x : heap)
            System.out.print(x + " ");
        System.out.println();
    }

    public int findMax() {
        return heap.get(heap.size() - 1);
    }

    public static void main(String[] args) {

        // Creating MinHeap
        MinHeap heap = new MinHeap();

        heap.insert(15);
        heap.insert(5);
        heap.insert(10);

        heap.insert(20);
        heap.insert(30);
        heap.insert(25);

        heap.insert(50);
        heap.insert(100);
        heap.insert(80);
        heap.insert(75);

        heap.insert(40);
        heap.insert(90);
        heap.insert(85);
        heap.insert(60);

        heap.display();

        // Testing the Kth smallest logic
        int k = 3;
        System.out.println("The " + k + "rd smallest element is: " + heap.findKthSmallest(k));

        // Make sure our original heap wasn't destroyed
        System.out.println("\n--- Performing Extractions ---");
        System.out.println("Extracted Min: " + heap.extractMin()); // Should be
        System.out.println("Extracted Min: " + heap.extractMin()); // Should be
        heap.display();

        System.out.println("Extracted Min: " + heap.extractMin());
        heap.display();
    }
}
