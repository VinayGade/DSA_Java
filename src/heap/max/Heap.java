package heap.max;

public class Heap {
    int[] harr;
    int capacity;
    int heap_size;

    public Heap(int cap) {
        heap_size = 0;
        capacity = cap;
        harr = new int[cap];
    }

    int parent(int i) { return (i - 1) / 2; }
    int left(int i) { return (2 * i + 1); }
    int right(int i) { return (2 * i + 2); }

    // Extracts the maximum value (the root) from the heap
    public int extractMax() {
        if (heap_size <= 0) {
            return -1;
        }

        if (heap_size == 1) {
            heap_size--;
            return harr[0];
        }

        int root = harr[0];
        harr[0] = harr[heap_size - 1];
        heap_size--;

        // Push the new root down to restore the Max Heap property
        MaxHeapify(0);

        return root;
    }

    // Inserts a new key into the Max Heap
    public void insert(int element) {
        if (heap_size == capacity)
            return;

        heap_size++;
        int i = heap_size - 1;
        harr[i] = element;

        // FLIPPED LOGIC: Float up if the current element is GREATER than its parent
        while (i != 0 && harr[i] > harr[parent(i)]) {
            swap(i, parent(i));
            i = parent(i);
        }
    }

    // Deletes a key at a specific index
    public void deleteKey(int i) {
        if (i < 0 || i >= heap_size) return;

        // Force the element to be the absolute largest integer so it floats to the root
        increaseKey(i, Integer.MAX_VALUE);

        // Pop it off the top
        extractMax();
    }

    // Increases value at index i to new_val (assumed to be greater than harr[i])
    void increaseKey(int i, int new_val) {
        harr[i] = new_val;
        while (i != 0 && harr[i] > harr[parent(i)]) {
            swap(i, parent(i));
            i = parent(i);
        }
    }

    // Sorts a subtree down to maintain Max Heap constraints
    void MaxHeapify(int i) {
        int l = left(i);
        int r = right(i);
        int largest = i;

        // FLIPPED LOGIC: Find if left or right child is LARGER than the parent
        if (l < heap_size && harr[l] > harr[i]) largest = l;
        if (r < heap_size && harr[r] > harr[largest]) largest = r;

        if (largest != i) {
            swap(i, largest);
            MaxHeapify(largest);
        }
    }

    public void preOrderTraversal(int index) {
        // Base case: if the index is out of the heap bounds, stop
        if (index >= heap_size) {
            return;
        }

        // 1. Visit Root
        System.out.print(harr[index] + " ");

        // 2. Traverse Left Subtree
        preOrderTraversal(2 * index + 1);

        // 3. Traverse Right Subtree
        preOrderTraversal(2 * index + 2);
    }

    public void traverse(){
        for (int i = 0; i < heap_size; i++) {
            System.out.print(harr[i] + " ");
        }
    }

    void swap(int i, int j) {
        int temp = harr[i];
        harr[i] = harr[j];
        harr[j] = temp;
    }

    public static void main(String[] arg) {
        // Display message for better readability
        System.out.println("The Max Heap is ");

        Heap maxHeap = new Heap(15);

        // Inserting nodes
        // Custom inputs
        maxHeap.insert(5);
        maxHeap.insert(3);
        maxHeap.insert(17);
        maxHeap.insert(10);
        maxHeap.insert(84);
        maxHeap.insert(19);
        maxHeap.insert(6);
        maxHeap.insert(22);
        maxHeap.insert(9);

        // Max-Heap pre-order Traversal
        maxHeap.preOrderTraversal(0);

        // Calling maxHeap() as defined above
        maxHeap.traverse();

        // Print and display the maximum value in heap
        System.out.println("The max val is "
                + maxHeap.extractMax());

        System.out.println("The 2nd Largest Element = "
                + maxHeap.extractMax());

        System.out.println("The 3rd Largest Element = "
                + maxHeap.extractMax());

        // Max-Heap Inorder Traversal
        maxHeap.traverse();
    }
}
