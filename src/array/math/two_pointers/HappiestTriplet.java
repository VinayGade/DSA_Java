package array.math.two_pointers;

/**
 Happiest Triplet

 You are given three arrays a[], b[], c[] of the same size .
 Find a triplet such that (maximum-minimum) in that triplet is the minimum of all the triplets.
 Triplet should be selected so that it should have one number from each of the three given arrays.
 This triplet is the happiest among all the possible triplets. Print the triplet in decreasing order.

 Note: If there are 2 or more smallest difference triplets,
 then the one with the smallest sum of its elements should be displayed.

 Input: a[] = [5, 2, 8] , b[] = [10, 7, 12] , c[] = [9, 14, 6]
 Output: [7, 6, 5]
 Explanation: The triplet [5, 7, 6]  has difference (maximum - minimum)= (7 - 5) = 2
 which is minimum of all triplets.

 Input: a[] = [15, 12, 18, 9] , b[] = [10, 17, 13, 8] , c[] = [14, 16, 11, 5]
 Output: [11, 10, 9]
 Explanation: Multiple triplets have the same minimum difference,
 and among them [11, 10, 9] has the smallest sum, so it is chosen.
 */

import java.util.Arrays;

public class HappiestTriplet {

    static int[] smallestDiff(int[] a, int[] b, int[] c) {

        int n = a.length; // size

        // sort all arrays

        Arrays.sort(a);
        Arrays.sort(b);
        Arrays.sort(c);

        int [] result = new int[3];

        int minDiff = Integer.MAX_VALUE;

        int i=0;
        int j=0;
        int k=0;

        while(i < n && j < n && k < n){

            int min = Math.min(a[i], Math.min(b[j], c[k]));
            int max = Math.max(a[i], Math.max(b[j], c[k]));

            int diff = max - min;

            if(diff < minDiff){
                minDiff = diff;  // find min difference

                result[0] = a[i];
                result[1] = b[j];
                result[2] = c[k];

            }

            if(min == a[i])
                i++;
            else if(min == b[j])
                j++;
            else k++;
        }

        Arrays.sort(result);

        // descending order triplet

        int temp = result[2];
        result[2] = result[0];
        result[0] = temp;

        return result;
    }

    public static void main(String[] args) {
        int[] a = {15, 12, 18, 9};
        int[] b = {10, 17, 13, 8};
        int[] c = {14, 16, 11, 5};

        int[] triplet = smallestDiff(a, b, c);

        System.out.print(triplet[0] +" "+ triplet[1] +" "+ triplet[2] );
    }
}
