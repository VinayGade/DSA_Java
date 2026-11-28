package sort;

public class HeapSortMinHeap {

    public static void heapSort(int[] array) {
        int n = array.length;

        // Build min heap
        buildMinHeap(array, n);

        // Extract elements from heap one by one
        for (int i = n - 1; i > 0; i--) {
            // Move current root (smallest) to the end
            swap(array, 0, i);

            // Heapify the reduced heap
            heapify(array, i, 0);
        }
    }

    private static void buildMinHeap(int[] arr, int n) {
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
    }

    private static int left(int root) {
        return 2 * root + 1;
    }

    private static int right(int root) {
        return 2 * root + 2;
    }

    private static void heapify(int[] array, int n, int root) {
        int smallest = root; // Initialize smallest as root
        int leftChild = left(root);
        int rightChild = right(root);

        // If left child is smaller than root
        if (leftChild < n && array[leftChild] < array[smallest]) {
            smallest = leftChild;
        }

        // If right child is smaller than smallest so far
        if (rightChild < n && array[rightChild] < array[smallest]) {
            smallest = rightChild;
        }

        // If smallest is not the root
        if (smallest != root) {
            // Swap root with smallest element
            swap(array, root, smallest);

            // Recursively heapify the affected sub-tree
            heapify(array, n, smallest);
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] array = {12, 11, 13, 5, 6, 100, 50, 80, 25, 40, 75, 90, 20, 10};

        System.out.println("Original array:");
        printArray(array);

        heapSort(array);

        System.out.println("\nSorted array (Descending via Min Heap):");
        printArray(array);
    }

    private static void printArray(int[] array) {
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
