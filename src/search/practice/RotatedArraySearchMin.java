package search.practice;

// LeetCode 153. Find Minimum in Rotated Sorted Array

public class RotatedArraySearchMin {

    public static int findMin(int[] num) {
        if (num == null || num.length == 0)
            return 0;

        if (num.length == 1)
            return num[0];

        int start = 0, end = num.length - 1;
        while (start < end) {
            int mid = (start + end) / 2;
            if (mid > 0 && num[mid] < num[mid - 1])
                return num[mid];

            if (num[start] <= num[mid] && num[mid] > num[end])
                start = mid + 1;
            else
                end = mid - 1;
        }
        return num[start];
    }

    public static void main(String[] args) {
        int[] nums = {4,5,6,7,10,1,2};
        int min = findMin(nums);
        System.out.println("Minimum = "+min);

        int [] arr = {7, 8, 1, 2, 3, 4, 5, 6};
        int minimium = findMinRotatedArray(arr);
        System.out.println("Minimum = " + minimium);
    }

    // approach 2: Find Pivot using Binary Search  ... best approach

    static int findPivot(int[] arr){

        int n = arr.length;
        int start = 0;
        int end = n - 1;

        while (start <= end){

            int mid = start + (end - start) / 2;

            if(arr[start] <= arr[end]){  // array is sorted
                return end;
            }

            // check if mid is Pivot
            if(mid < n-1 && arr[mid] > arr[mid+1]){

                //arr[mid] > arr[mid+1] ... sorted array begins with arr[mid+1]
                return mid;
            }

            // decide which half part of the array to search

            if(arr[mid] > arr[end]){
                start = mid+1;
            }else{
                end = mid;
            }
        }
        return n-1; // edge case: fully sorted array.
    }

    static int findMinRotatedArray(int[] arr) {

        int pivot = findPivot(arr);
        int minIndex = (pivot + 1) % arr.length;

        return arr[minIndex];
    }

    /*
    Observation:

Sorted and Rotated Property

If the array were not rotated, the smallest element would simply be the first element.

After rotation, the array can be seen as two sorted halves:

[rotated part] + [remaining part]
The pivot point is where the order breaks. Example: [4,5,6,7,0,1,2] → pivot is at 7 → 0.

Pivot Element

The minimum element is the one right after the pivot (where a bigger element is followed by a smaller one).
If the array is not rotated, the pivot is at the end, so the first element is the minimum.
Binary Search Application

Binary search can be used to find this pivot in O(log n):

If the middle element is greater than the last element, the pivot lies to the right.
Otherwise, the pivot lies to the left (or is the middle itself).

Algorithm:

Initialize two pointers: start = 0, end = n - 1.

While start < end:

Compute mid = (start + end) / 2.

If nums[mid] > nums[end]:

The minimum is in the right half → start = mid + 1.
Else:

The minimum is in the left half (including mid) → end = mid.
At the end, start (or end) points to the minimum element.
    * */
}
