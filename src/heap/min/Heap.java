package heap.min;

public class Heap {

    int[] minHeap;
    int capacity;
    int heap_size;

    Heap(int cap) {
        heap_size = 0;
        capacity = cap;
        minHeap = new int[cap];
    }

    int parent(int i) { return (i - 1) / 2; }

    int left(int i) { return (2 * i + 1); }

    int right(int i) { return (2 * i + 2); }

    // Function to extract minimum value in heap and then to store
    // next minimum value at first index.
    int extractMin() {

        if (heap_size <= 0) {
            return -1;
        }

        if(heap_size == capacity){
            return Integer.MAX_VALUE;
        }

        if(heap_size == 1){
            heap_size--;
            return minHeap[0];
        }

        // Save the root value to return later
        int root = minHeap[0];

        // Move the last element to the root, then shrink size
        minHeap[0] = minHeap[heap_size - 1];
        minHeap[heap_size-1] = 0;
        heap_size--;

        // Push the new root down to its correct position
        MinHeapify(0);
        return root;
    }

    // Function to insert a value in Heap.
    void insertKey(int element) {

        if(heap_size == capacity)
            return;

        heap_size++;

        int i = heap_size - 1;
        minHeap[i] = element;

        // Float the element up until heap property is restored
        while(i != 0 && minHeap[parent(i)] > minHeap[i]){
            swap(i, parent(i));
            i = parent(i);
        }
    }

    // Function to delete a key at ith index.
    void deleteKey(int i) {
        // Out of bounds check
        if (i < 0 || i >= heap_size) {
            return;
        }

        // Step 1: Force it to be the absolute minimum value so it floats to root
        decreaseKey(i, Integer.MIN_VALUE);

        // Step 2: Remove the root element
        extractMin();
    }

    // Function to change value at ith index and store that value at first index.
    void decreaseKey(int i, int new_val) {
        minHeap[i] = new_val;
        while (i != 0 && minHeap[parent(i)] > minHeap[i]) {
            swap(i, parent(i));
            i = parent(i);
        }
    }

    /* You may call below MinHeapify function in
      above codes. Please do not delete this code
      if you are not writing your own MinHeapify */
    void MinHeapify(int i) {
        int l = left(i);
        int r = right(i);
        int smallest = i;
        if (l < heap_size && minHeap[l] < minHeap[i])
            smallest = l;
        if (r < heap_size && minHeap[r] < minHeap[smallest])
            smallest = r;
        if (smallest != i) {
            swap(i, smallest);
            MinHeapify(smallest);
        }
    }

    void preOrderTraversal(int index) {
        // Base case: if the index is out of the heap bounds, stop
        if (index >= heap_size) {
            return;
        }

        // 1. Visit Root
        System.out.print(minHeap[index] + " ");

        // 2. Traverse Left Subtree
        preOrderTraversal(2 * index + 1);

        // 3. Traverse Right Subtree
        preOrderTraversal(2 * index + 2);
    }

    void traverse(){
        for (int i = 0; i < heap_size; i++) {
            System.out.print(minHeap[i] + " ");
        }
    }

// To initiate: preOrderTraversal(0);

    void swap(int i, int j){
        int temp = minHeap[i];
        minHeap[i] = minHeap[j];
        minHeap[j] = temp;
    }

    public static void main(String[] args) {

        int MAX_CAPACITY = 10;
        Heap heap = new Heap(MAX_CAPACITY);

            heap.insertKey(4);
            heap.insertKey(2);
            heap.insertKey(1);
            heap.insertKey(5);
            int min = heap.extractMin();
            System.out.println("\nHeap Min = "+min);

            System.out.println("\nMin Heap: Preorder Traversal = ");
            heap.preOrderTraversal(0);

            heap.insertKey(10);
            heap.insertKey(12);
            heap.insertKey(7);
            heap.insertKey(15);
            heap.insertKey(6);
            heap.insertKey(8);
            heap.deleteKey(0);

            System.out.println("\nMin Heap: Preorder Traversal = ");
            heap.preOrderTraversal(0);

            min = heap.extractMin();
            System.out.println("\nHeap Min = "+min);

        System.out.println("\nMin Heap: Inorder Traversal = ");
        heap.traverse();
    }
}

/*
Binary Heap Operations:
A binary heap is a Binary Tree with the following properties:

1) Its a complete tree (All levels are completely filled
except possibly the last level and the last level has all keys as left as possible).
This property of Binary Heap makes them suitable to be stored in an array.

2) A Binary Heap is either Min Heap or Max Heap.
 In a Min Binary Heap, the key at the root must be minimum among all keys present in Binary Heap.
 The same property must be recursively true for all nodes in Binary Tree.
 Max Binary Heap is similar to MinHeap.

You are given an empty Binary Min Heap and some queries.
your task is to implement the three methods insertKey,  deleteKey,  and extractMin
on the Binary Min Heap and call them as per the query given below:

1) 1  x  (a query of this type means to insert an element in the min-heap with value x )

2) 2  x  (a query of this type means to remove an element at position x from the min-heap)

3) 3  (a query like this removes the min element from the min-heap and prints it ). Examples :

Input:

Q = 7

Queries:

insertKey(4)

insertKey(2)

extractMin()

insertKey(6)

deleteKey(0)

extractMin()

extractMin()Output: [2, 6, -1]

Explanation: In the first test case for

query

insertKey(4) the heap will have  {4}

insertKey(2) the heap will be {2 4}

extractMin() removes min element from

  heap ie 2 and prints it

  now heap is {4}

insertKey(6) inserts 6 to heap now heap

  is {4 6}

deleteKey(0) delete element at position 0

of the heap,now heap is {6}

extractMin() remove min element from heap

ie 6 and prints it  now the

  heap is empty

extractMin() since the heap is empty thus

no min element exist so -1

  is printed.

Input:Q = 5

Queries:

insertKey(8)

insertKey(9)

deleteKey(1)

extractMin()

extractMin()Output: [8, -1].

* */
