package search.practice;

// Kth missing positive
/*
You are given a sorted array of distinct positive integers in strictly increasing order
and a number k.

Your task is to determine the k-th smallest positive integer that does not appear in the array.

input:
2
4 4
3 5 6 10
4 6
1 4 5 8

output:
7
10

Explanation:
For the first test case the missing positive numbers are: 1,2,4,7,8,9....
4th missing number is 7.
* */

public class KthMissing {

    public static int findKthPositive(int[] arr, int k) {

        int n = arr.length;

        int left = 0;
        int right = n-1;

        int missing = 1;

        while(left <= right){
            int mid = left + (right - left) / 2;
            missing = arr[mid] - (mid+1);

            if(missing < k){
                left = mid + 1;
            }else{
                right = mid - 1;
            }
        }
        return left + k;
    }

    public static void main(String[] args) {

        int[] arr = {3, 5, 6, 10};

        int k = 4;

        int missing = findKthPositive(arr, k);

        System.out.print(missing);
    }
}
