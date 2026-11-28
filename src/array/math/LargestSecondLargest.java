package array.math;

import java.util.Scanner;

// Largest and Second Largest

/*
You are given an array A of size N
Find the maximum sum of two distinct integers in the array.

Note: It is guaranteed that there exist at least two distinct integers in the array.

input:
4
3
4 1 6
7
3 7 2 1 1 5 3
5
8 2 9 4 9
2
1 2

output:
10
12
17
3
* */


public class LargestSecondLargest {

    public static int calculateSum(int[] arr, int n){

        int largest = 0;
        int secondLargest = 0;

        for(int i=0; i<n; i++){
            if(largest < arr[i]){
                largest = arr[i];
            }
        }

        for(int j=0; j<n; j++){
            if(arr[j] != largest){
                if(secondLargest < arr[j]){
                    secondLargest = arr[j];
                }
            }
        }

        int sum = largest + secondLargest;
        return sum;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = scanner.nextInt();
            }

            int sum = calculateSum(arr, n);

            System.out.println(sum);
        }
    }
}
