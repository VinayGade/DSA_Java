package sort.problems;

// Codechef : 2to3stars : Sort by Adjacent Swaps

/*
 given an array A of size n, you can only perform the adjacent swaps on the array,
 i.e. you can choose an index i (0 <= i <= n-2) and swap the values present in
A[i], A[i+1].
Sort the array using minimum number of adjacent swap operations.
Note : there may be multiple possible outputs, you can print any of them.

input:
3
3 2 1

output:
3
0 1 0
* */

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class AdjacentSwaps {

    public static void main(String[] args) throws java.lang.Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());

        String[] input = br.readLine().trim().split("\\s+");
        int[] A = new int[n];
        for (int i = 0; i < n; i++) {
            A[i] = Integer.parseInt(input[i]);
        }

        List<Integer> swapIndices = new ArrayList<>();

        // Modified Bubble Sort to track swap indices
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (A[j] > A[j + 1]) {
                    // Swap A[j] and A[j+1]
                    int temp = A[j];
                    A[j] = A[j + 1];
                    A[j + 1] = temp;

                    // Record the index where the swap took place
                    swapIndices.add(j);
                    swapped = true;
                }
            }
            // If no two elements were swapped in the inner loop, the array is sorted
            if (!swapped) {
                break;
            }
        }

        // Print total number of swaps
        System.out.println(swapIndices.size());

        // Print the swap indices separated by space
        StringBuilder sb = new StringBuilder();
        for (int idx : swapIndices) {
            sb.append(idx).append(" ");
        }
        System.out.println(sb.toString().trim());
    }
}
