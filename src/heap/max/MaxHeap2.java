package heap.max;

// Java program to implement Max Heap

// root - largest element than its children
public class MaxHeap2 {
    private int[] Heap;
    private int size;
    private int maxSize;

    // Constructor to initialize an
    // empty max heap with given maximum
    // capacity
    public MaxHeap2(int maxsize) {
        // This keyword refers to current instance itself
        this.maxSize = maxsize;
        this.size = 0;
        Heap = new int[this.maxSize];
    }

    // Method 1
    // Returning position of parent
    private int parent(int pos) { return (pos - 1) / 2; }

    // Method 2
    // Returning left children
    private int leftChild(int pos) { return (2 * pos) + 1; }

    // Method 3
    // Returning right children
    private int rightChild(int pos){ return (2 * pos) + 2; }

    // Method 4
    // Returning true of given node is leaf
    private boolean isLeaf(int pos) {
        return (pos > (size / 2) && pos <= size);
    }

    // Method 5
    // Swapping nodes
    private void swap(int fpos, int spos) {
        int tmp = Heap[fpos];
        Heap[fpos] = Heap[spos];
        Heap[spos] = tmp;
    }

    // Method 6
    // Recursive function to max heapify given subtree
    private void maxHeapify(int pos) {
        if (isLeaf(pos))
            return;

        if (Heap[pos] < Heap[leftChild(pos)]
                || Heap[pos] < Heap[rightChild(pos)]) {

            if (Heap[leftChild(pos)]
                    > Heap[rightChild(pos)]) {
                swap(pos, leftChild(pos));
                maxHeapify(leftChild(pos));
            }
            else {
                swap(pos, rightChild(pos));
                maxHeapify(rightChild(pos));
            }
        }
    }

    // Method 7
    // Inserts a new element to max heap
    public void insert(int element) {
        Heap[size] = element;

        // Traverse up and fix violated property
        int current = size;
        while (Heap[current] > Heap[parent(current)]) {
            swap(current, parent(current));
            current = parent(current);
        }
        size++;
    }

    // Method 8
    // To display heap
    public void print() {

        System.out.print("\n Display Max Heap elements :");

        for(int i=0;i<size/2;i++){

            System.out.print("Parent Node : " + Heap[i] );

            if(leftChild(i)<size) //if the child is out of the bound of the array
                System.out.print( " Left Child Node: " + Heap[leftChild(i)]);

            if(rightChild(i)<size) //if the right child index must not be out of the index of the array
                System.out.print(" Right Child Node: "+ Heap[rightChild(i)]);

            System.out.println(); //for new line

        }

    }

    // inorder traversal of heap
    public void display(){
        System.out.println("\n Traverse Max Heap : Inorder");
        for(int i=0; i<size; i++){
            System.out.print(Heap[i]+" ");
        }
    }

    // Method 9
    // Remove an element from max heap
    public int extractMax() {
        int popped = Heap[0];
        Heap[0] = Heap[--size];
        maxHeapify(0);
        return popped;
    }

    // Method 10
    // main dri er method
    public static void main(String[] arg) {
        // Display message for better readability
        System.out.println("The Max Heap is ");

        MaxHeap2 maxHeap = new MaxHeap2(15);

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

        // Max-Heap Inorder Traversal
        maxHeap.display();

        // Calling maxHeap() as defined above
        maxHeap.print();

        // Print and display the maximum value in heap
        System.out.println("The max val is "
                + maxHeap.extractMax());

        System.out.println("The 2nd Largest Element = "
                + maxHeap.extractMax());

        System.out.println("The 3rd Largest Element = "
                + maxHeap.extractMax());

        // Max-Heap Inorder Traversal
        maxHeap.display();
    }
}

