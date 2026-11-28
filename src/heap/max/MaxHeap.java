package heap.max;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

// Efficient Max-Heap implementation using ArrayList

public class MaxHeap {

    private final List<Integer> heap;

    // Default Constructor
    public MaxHeap() {
        heap = new ArrayList<>();
    }

    // Copy Constructor (Used for non-destructive Kth largest evaluation)
    public MaxHeap(MaxHeap otherHeap) {
        this.heap = new ArrayList<>(otherHeap.heap);
    }

    // Node relationship helper indexing formulas
    private int parent(int i) { return (i - 1) / 2; }
    private int left(int i)   { return 2 * i + 1; }
    private int right(int i)  { return 2 * i + 2; }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public int size() {
        return heap.size();
    }

    /**
     * Inserts a new element into the heap.
     */
    public void insert(int key) {
        heap.add(key);
        heapifyUp(heap.size() - 1);
    }

    /**
     * Sifts the element up to its correct hierarchical layer.
     */
    private void heapifyUp(int i) {
        while (i > 0) {
            int p = parent(i);
            // CRITICAL CHANGE: Parent must be LARGER than child. If parent is smaller, swap.
            if (heap.get(i) > heap.get(p)) {
                Collections.swap(heap, i, p);
                i = p;
            } else {
                break;
            }
        }
    }

    /**
     * Extracts and returns the maximum element (the root) from the heap.
     */
    public int extractMax() {
        if (heap.isEmpty()) {
            throw new NoSuchElementException("Heap underflow: The heap is empty!");
        }

        int maxVal = heap.get(0);
        int n = heap.size();

        // Overwrite the root item with the final leaf element
        heap.set(0, heap.get(n - 1));

        // Remove the duplicate final leaf element
        heap.remove(n - 1);

        // Push down the new root if elements remain
        if (!heap.isEmpty()) {
            heapifyDown(0);
        }

        return maxVal;
    }

    /**
     * Sifts the element down to maintain the Max-Heap structural constraints.
     */
    private void heapifyDown(int i) {
        int n = heap.size();

        while (i < n) {
            int largest = i;
            int l = left(i);
            int r = right(i);

            // CRITICAL CHANGE: Look for the LARGEST value between parent and children
            if (l < n && heap.get(l) > heap.get(largest)) {
                largest = l;
            }

            if (r < n && heap.get(r) > heap.get(largest)) {
                largest = r;
            }

            if (largest != i) {
                Collections.swap(heap, i, largest);
                i = largest; // Step down deeper into the branch tree
            } else {
                break;
            }
        }
    }

    /**
     * Non-destructive method to locate the Kth largest element.
     * Complexity: O(K log N)
     */
    public int findKthLargest(int k) {
        if (k <= 0 || k > heap.size()) {
            throw new IllegalArgumentException("Requested order index 'k' out of bounds.");
        }

        // Clone our active dataset onto a playground heap clone
        MaxHeap tempHeap = new MaxHeap(this);

        int result = -1;
        // Pop the top max values sequentially until hitting the target rank
        for (int i = 0; i < k; i++) {
            result = tempHeap.extractMax();
        }

        return result;
    }

    /**
     * Outputs structural contents.
     */
    public void display() {
        System.out.print("Max Heap internal state: ");
        for (int x : heap) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    /**
     * Main Driver Execution
     */
    public static void main(String[] args) {
        MaxHeap maxHeap = new MaxHeap();

        // Populate sample data sets
        maxHeap.insert(15);
        maxHeap.insert(5);
        maxHeap.insert(10);
        maxHeap.insert(20);
        maxHeap.insert(30);
        maxHeap.insert(25);
        maxHeap.insert(50);

        // Expected output structural root should definitely be 50
        maxHeap.display();

        // 1st largest: 50, 2nd largest: 30, 3rd largest: 25, 4th largest: 20
        int k = 3;
        System.out.println("The " + k + "rd largest element is: " + maxHeap.findKthLargest(k));

        System.out.println("\n--- Testing Sequential Max Extractions ---");
        System.out.println("Extracted Max: " + maxHeap.extractMax()); // Should pull 50
        System.out.println("Extracted Max: " + maxHeap.extractMax()); // Should pull 30

        // Confirming the underlying storage container layout was preserved intact
        maxHeap.display();
    }
}
