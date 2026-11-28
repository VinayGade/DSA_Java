package search.practice;

/*
codechef/practice/binary-search
Upper Bound in a Sorted Array
*/
/*
You are given a sorted array of integers arr[] .its sise 'n'.
find the upper bound of x.
The upper bound of x is smallest element at index 'i' such that : arr[i] > x
if no such element / index exists return n.

input:
6
1 3 5 7 9 11
6

output:
3

input:
5
2 4 4 4 6
4

output:
4
*/

/*
codechef/practice/binary-search
Lower Bound

You are given a sorted array of integers arr[] .its sise 'n'.
find the lower bound of x.
The lower bound of x is smallest element at index 'i' such that : arr[i] >= x
if no such element / index exists return n.

input:
6 7
2 4 6 8 10 12

output:
3

input:
5 -1
0 1 2 3 4

output:
0

* */
public class UpperBound {

    static int upperBound(int[] arr, int x) {

        //int n = arr.length;

        int low = 0;
        int high = arr.length;

        while(low < high){
            int mid = low + (high-low) / 2;
            if(arr[mid] <= x){
                low = mid+1;
            }else{
                high = mid;
            }
        }
        return low;
    }

    static int lowerBound(int[] arr, int x) {

        //int n = arr.length;

        int low = 0;
        int high = arr.length;

        while(low < high){
            int mid = low + (high-low) / 2;
            if(arr[mid] < x){
                low = mid+1;
            }else{
                high = mid;
            }
        }
        return low;
    }

    public static void main(String[] args) {
        int n = 6;
        int arr[] = {1, 3, 5, 7, 9, 11};
        int x = 6;
        int upper = upperBound(arr, x);
        System.out.println(upper);

        int key = 7;
        int[] arr2 = {2, 4, 6, 8, 10, 12};

        int lower = lowerBound(arr2, key);
        System.out.println(lower);
    }
}
