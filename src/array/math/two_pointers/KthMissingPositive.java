package array.math.two_pointers;

//LeetCode 1539. Kth Missing Positive Number

//Kth Missing Positive Number in a Sorted Array

/*
Given a sorted array of distinct positive integers arr[],
You need to find the kth positive number that is missing from the arr[].

Input: arr[] = [2, 3, 4, 7, 11], k = 5
Output: 9
Explanation: Missing are 1, 5, 6, 8, 9, 10… and 5th missing number is 9.

Input: arr[] = [3, 5, 9, 10, 11, 12], k = 2
Output: 2
Explanation: Missing are 1, 2, 4, 6… and 2nd missing number is 2.

Input: arr[] = [1, 2, 3], k = 2
Output: 5
Explanation: Missing are 4, 5, 6… and 2nd missing number is 5.

Input: arr = [1,2,3,4], k = 2
Output: 6
Explanation: The missing positive integers are [5,6,7,...].
The 2nd missing positive integer is 6.
* */
public class KthMissingPositive {

    public static int kthMissing(int[] arr, int k) {

        int n = arr.length;

        int j = 1;
        int i = 0;

        while( k >= 1 && i < n){
            if(arr[i] == j){
                i++;
            } else {
                k--;
            }
            j++;
        }
        if(k!=0){
            return j+k-1;
        }
        return j-1;
    }

    public static void main(String[] args) {
        int[] arr = {3, 5, 9, 10, 11, 12};
        int k = 2;

        int kthMissing = kthMissing(arr, k);
        System.out.print(kthMissing);
    }
}
