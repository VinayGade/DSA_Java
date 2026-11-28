package sort.problems;

/*
CodeChef : Count Inversions

Chef has an array arr consisting of integers and wants to know
how far the array is from being sorted. N is the size of the array.

Two elements arr[i] and arr[j] form an inversion if:

arr[i] > arr[j]
i < j

An inversion indicates that the array is not sorted.
 Count the total number of inversions in the array.

 input:
 5
3 1 4 2 5

output:
3

The inversions are:

(3, 1) -> indices (0, 1)
(3, 2) -> indices (0, 3)
(4, 2) -> indices (2, 3)
Total inversions = 3.

 input:
4
10 20 30 40

output:
0

input:
6
8 6 7 5 3 1

output:
14

The inversions are:

(8, 6), (8, 7), (8, 5), (8, 3), (8, 1) -> 5 inversions
(6, 5), (6, 3), (6, 1) -> 3 inversions
(7, 5), (7, 3), (7, 1) -> 3 inversions
(5, 3), (5, 1) -> 2 inversions
(3, 1) -> 1 inversion
Total inversions = 5 + 3 + 3 + 2 + 1 = 14.

Input: arr[] = [2, 4, 1, 3, 5]
Output: 3
Explanation: The sequence 2, 4, 1, 3, 5 has three inversions (2, 1), (4, 1), (4, 3).

Input: arr[] = [10, 10, 10]
Output: 0
Explanation: As all the elements of array are same, so there is no inversion count.
* */

public class CountInversions {

    public static long countInversions(int[] arr, int n){

        return mergeSort(arr, new int[n], 0, n-1);
    }

    static long mergeSort(int[] arr, int[] temp, int left, int right){
        long count = 0;

        if(left < right){
            int mid = left + (right - left) / 2;

            count += mergeSort(arr, temp, left, mid);
            count += mergeSort(arr, temp, mid+1, right);

            count += merge(arr, temp, left, mid, right);
        }
        return count;
    }

    static long merge(int[] arr, int[] C, int left, int mid, int right){

        long count = 0;

        int i = left;
        int j = mid+1;
        int k = left;

        while(i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                C[k++] = arr[i++];
            } else {
                C[k++] = arr[j++];
                count += (mid - i + 1);
            }
        }
        while(i <= mid){
            C[k++] = arr[i++];
        }
        while(j <= right){
            C[k++] = arr[j++];
        }
        i = left;
        while(i <= right){
            arr[i] = C[i];
            i++;
        }
        return count;
    }

    // Merge Sort + 1 extra line of code

    static long inversionCount(int arr[]) {
        return mergeSort(arr, 0, arr.length-1);
    }

    static long mergeSort(int[] arr, int left, int right){
        long count = 0;

        if(left < right){
            int mid = (left + right) / 2;

            count += mergeSort(arr, left, mid);
            count += mergeSort(arr, mid+1, right);
            count += merge(arr, left, mid, right);
        }
        return count;
    }

    static long merge(int[] arr, int left, int mid, int right){

        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for(int i=0; i<n1; i++){
            L[i] = arr[left + i];
        }

        for(int j=0; j<n2; j++){
            R[j] = arr[mid + 1 + j];
        }

        int i=0, j=0, k=left;
        long inversions = 0;

        while(i < n1 && j < n2){
            if(L[i] <= R[j]){
                arr[k] = L[i];
                k++;
                i++;
            }else{
                arr[k] = R[j];
                k++;
                j++;
                inversions += (n1 - i);
            }
        }

        while(i < n1){
            arr[k] = L[i];
            k++;
            i++;
        }

        while(j < n2){
            arr[k] = R[j];
            k++;
            j++;
        }

        return inversions;
    }

    public static void main(String[] args) {
        /*
        input:
        5
3 1 4 2 5

    output: 3
        * */

        int n = 5;
        int[] arr= {3, 1, 4, 2, 5};

        long count = countInversions(arr, n);

        System.out.print("inversion count = "+count);
    }
}
