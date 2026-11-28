package heap.problems;

import java.util.ArrayList;
import java.util.Collections;

/*
Find K Smallest Sum Pairs:

Given two integer arrays arr1[] and arr2[] sorted in ascending order and an integer k,
your task is to find k pairs with the smallest sums, such that one element of each pair
belongs to arr1[] and the other belongs to arr2[].

Return the list of these k pairs, where each pair is represented as [arr1[i], arr2[j]].

Note: You can return any possible k pairs with the smallest sums

input:
 arr1[] = [1, 7, 11], arr2[] = [2, 4, 6], k = 3

output:
 [1, 2], [1, 4], [1, 6].

 Explanation: All possible combinations of elements from the two arrays are:
[1, 2], [1, 4], [1, 6], [7, 2], [7, 4], [7, 6], [11, 2], [11, 4], [11, 6].
Among these, the three pairs with the minimum sums are [1, 2], [1, 4], [1, 6].

 Input: arr1[] = [1, 3], arr2[] = [2, 4] k = 2

 output: [1, 2], [3, 2].

 Explanation: All possible combinations are [1, 2], [1, 4], [3, 2], [3, 4].
Among these, the two pairs with the minimum sums are [1, 2], [3, 2].
* */

public class SmallestSumPairsK {

    static ArrayList<ArrayList<Integer>> kSmallestPair(int[] arr1, int[] arr2, int k) {

        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        int n = arr1.length;
        int m = arr2.length;

        // list of all pairs from arr1[] and arr2[]
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                ArrayList<Integer> pair = new ArrayList<>();
                pair.add(arr1[i]);
                pair.add(arr2[j]);
                list.add(pair);
            }
        }
        /*
        Collections.sort(list, (a, b) ->
                (a.get(0) + a.get(1)) - (b.get(0) + b.get(1)) );
         */

        list.sort((a, b) ->
                (a.get(0) + a.get(1)) - (b.get(0) + b.get(1)));

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        for(int i = 0; i< Math.min(k, list.size()); i++){

            result.add(list.get(i));
        }

        return result;
    }

    public static void main(String[] args) {

        int[] arr1= {1, 7, 11};
        int arr2[] = {2, 4, 6};
        int k = 3;

        ArrayList<ArrayList<Integer>> kSmallestPairs = kSmallestPair(arr1, arr2, k);

        for(ArrayList<Integer> pair: kSmallestPairs){
            System.out.println(pair.get(0) + " " + pair.get(1));
        }
    }

}
