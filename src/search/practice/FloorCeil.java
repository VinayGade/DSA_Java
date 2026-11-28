package search.practice;

/*
You are given a sorted list of integers arr and a target integer k.
 Your task is to determine two values:

 1. The floor of k : The largest number in arr such that , number <= k
 1. The ceil of k : The smallest number in arr such that , number >= k

 If either the floor or the ceiling does not exist, return -1.

 input:
 3
6 6
1 3 5 7 9 11
5 10
2 4 6 8 10
4 3
5 10 15 20

output:
5 7
10 10
-1 5
* */
public class FloorCeil {

    public int[] findFloorCeil(int[] arr, int k) {
        int n = arr.length;

        int floor = -1;
        int ceil = -1;
        int left = 0;
        int right = n - 1;

        // find floor using binary search

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (arr[mid] == k) {
                floor = k;
                ceil = k;
                return new int[] {
                        floor,
                        ceil
                };
            } else if (arr[mid] < k) {
                floor = arr[mid];
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        ceil = findCeil(arr, 0, n-1, k);

        return new int[] {
                floor,
                ceil
        };
    }

    // find ceil using binary search
    private int findCeil(int[] arr, int left, int right, int k){
        int ceil = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] < k) {
                left = mid + 1;
            } else {
                ceil = arr[mid];
                right = mid - 1;
            }
        }
        return ceil;
    }
}
