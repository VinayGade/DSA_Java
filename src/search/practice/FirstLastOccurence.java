package search.practice;

// First and last occurrence of a given number

/*
First and last occurrence of a given number

given a sorted array of integers : arr ... All elements in ascending order.
Find the first and last positions of a given integer key.

if key  is not present in the array, return {-1,-1}

input:
3
7 5
1 3 3 5 5 5 7
5 7
2 4 6 8 10
0 1

output:
3 5
-1 -1
-1 -1
* */

public class FirstLastOccurence {

    public static int[] searchRange(int[] arr, int key) {
        int first = searchFirst(arr, key);
        int last = searchLast(arr, key);
        return new int[]{first, last};
    }

    public static int searchFirst(int[] arr, int key) {

        int low = 0;
        int high = arr.length - 1;
        int first = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (key < arr[mid]) {
                high = mid - 1;
            } else if (key > arr[mid]) {
                low = mid + 1;
            } else {
                first = mid;
                high = mid - 1;
            }
        }

        return first;

    }

    public static int searchLast(int[] arr, int key) {

        int low = 0;
        int high = arr.length - 1;
        int last = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (key < arr[mid]) {
                high = mid - 1;
            } else if (key > arr[mid]) {
                low = mid + 1;
            } else {
                last = mid;
                low = mid + 1;
            }
        }
        return last;
    }

    public static void main(String[] args) {

        int[] arr = {1, 3, 3, 5, 5, 5, 7};
        int key = 5;

        int[] occurences = searchRange(arr, key);

        System.out.print(occurences[0]+" "+occurences[1]);
    }
}
