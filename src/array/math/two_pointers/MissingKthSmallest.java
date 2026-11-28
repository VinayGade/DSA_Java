package array.math.two_pointers;

// Kth missing positive

/*
You are given a sorted array of distinct positive integers in strictly increasing order and
number k
Determine the k-th smallest positive integer that does not appear in the array.

input:

2
4 4
3 5 6 10
4 6
1 4 5 8

output:

7
10
* */

import java.util.Scanner;

public class MissingKthSmallest {

    // returns kth smallest positive missing number
    public static int findKthPositive(int[] arr, int k) {

        // int n = arr.length;
        // int last = arr[n - 1];
        // int missing = 1;

        int missing = 0;
        int count = 0;

        int j = 0;
        for(int i = 1; count < k; i++){
            if(j < arr.length && i == arr[j]){
                j++;
            }else{
                missing = i;
                count++;
            }
        }

        return missing;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        while(--t >= 0){
            int n = scanner.nextInt();
            int k = scanner.nextInt();
            int[] arr = new int[n];
            for(int i=0; i<n; i++){
                arr[i] = scanner.nextInt();
            }
            int missing = findKthPositive(arr, k);
            System.out.println(missing);
        }
    }
}
