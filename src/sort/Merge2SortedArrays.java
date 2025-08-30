package sort;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

// Union of 2 sorted arrays

/*
two sorted arrays a[] and b[], where each array may contain duplicate elements ,
the task is to return the elements in the union of the two arrays in sorted order.

Union of two arrays can be defined as the set containing distinct common elements
that are present in either of the arrays

Input: a[] = [1, 2, 3, 4, 5], b[] = [1, 2, 3, 6, 7]
Output: [1, 2, 3, 4, 5, 6, 7]
Explanation: Distinct elements including both the arrays are: 1 2 3 4 5 6 7.

Input: a[] = [2, 2, 3, 4, 5], b[] = [1, 1, 2, 3, 4]
Output: [1, 2, 3, 4, 5]
Explanation: Distinct elements including both the arrays are: 1 2 3 4 5.

Input: a[] = [1, 1, 1, 1, 1], b[] = [2, 2, 2, 2, 2]
Output: [1, 2]
Explanation: Distinct elements including both the arrays are: 1 2.
* */
public class Merge2SortedArrays {

    public static ArrayList<Integer> merge(int[] a, int[] b){

        int n = a.length;
        int m = b.length;

        int left = 0;
        int right = 0;

        Set<Integer> sortedSet = new LinkedHashSet<>();

        while(left < n && right < m){

            if(a[left] <= b[right]){
                sortedSet.add(a[left]);
                left++;
            }else{
                sortedSet.add(a[right]);
                right++;
            }
        }
        while(left < n){
            sortedSet.add(a[left]);
            left++;
        }
        while(right < m){
            sortedSet.add(b[right]);
            right++;
        }

        ArrayList<Integer> mergedSorted = new ArrayList<>(sortedSet);

        return mergedSorted;
    }

    public static void main(String[] args) {

        int[] a = {1, 2, 3, 4, 5};
        int[] b = {1, 2, 3, 6, 7};

        ArrayList<Integer> sorted = merge(a, b);

        for(int x: sorted){
            System.out.print(x+" ");
        }
    }
}
