package sort;

public class HeapSort {

    public static void heapSort(int[] array) {
        int n = array.length;

        // Build max heap
        buildMaxHeap(array, n);
        /*
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(array, n, i);
        }
         */

        // Extract elements from heap one by one
        for (int i = n - 1; i > 0; i--) {
            // Move current root to the end
            swap(array,0,i);
            /*
            int temp = array[0];
            array[0] = array[i];
            array[i] = temp;
             */

            // Heapify the reduced heap
            heapify(array, i, 0);
        }
    }

    private static void buildMaxHeap(int[] arr, int n){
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
        int largest = root; // Initialize largest as root
        int leftChild = left(root);
        int rightChild = right(root);

        // If left child is larger than root
        if (leftChild < n && array[leftChild] > array[largest]) {
            largest = leftChild;
        }

        // If right child is larger than largest so far
        if (rightChild < n && array[rightChild] > array[largest]) {
            largest = rightChild;
        }

        // If largest is not the root
        if (largest != root) {
            // Swap root with largest element
            swap(array, root, largest);
            /*
            int temp = array[root];
            array[root] = array[largest];
            array[largest] = temp;
             */
            // Recursively heapify the affected sub-tree
            heapify(array, n, largest);
        }
    }

    private static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] array = {12, 11, 13, 5, 6, 7, 100, 90, 50, 40, 25, 10, 80, 75, 20};

        System.out.println("Original array:");
        for (int num : array) {
            System.out.print(num + " ");
        }

        heapSort(array);

        System.out.println("\nSorted array:");
        for (int num : array) {
            System.out.print(num + " ");
        }
    }
}