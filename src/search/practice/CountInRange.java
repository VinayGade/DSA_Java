package search.practice;

import java.util.ArrayList;
import java.util.Arrays;

/*
Elements in range [a, b]

Given an unsorted array arr[] and a 2D array queries[][] of size q,
where each query is in the form of [a, b]. For each query,
count how many elements in arr[] lie within the range [a, b],

elements satisfying a ≤ x ≤ b.

Return the results for all queries as a list of integers,
where each integer corresponds to the count of elements in the respective query range.
* */

        /*

Input: arr[] = [1, 4, 2, 8, 5], queries[][] = [[1, 4], [3, 6], [0, 10]]
Output: [3, 2, 5]

Input: arr[] = [10, 20, 30, 40, 50], queries[][] = [[5, 15], [25, 45], [10, 50]]
Output: [1, 2, 5]

18 11 5

3
50 60
38 41
36 59
        */

public class CountInRange {

    public static ArrayList<Integer> countInRange(int[] arr, int[][] queries) {

        int n = arr.length;
        Arrays.sort(arr);

        ArrayList<Integer> counts = new ArrayList<>();

        for(int[] query: queries){
            int a = query[0];
            int b = query[1];

            if(a > arr[n-1] || b < arr[0]){
                counts.add(0);
            }
            else{
                int count = countInRange(arr, a, b, n);
                counts.add(count);
            }
        }

        return counts;
    }

    // 2 - pointers
    public static int countInRange(int[] arr, int a, int b, int n){

        int i = 0;
        while(arr[i] < a){
            i++;
        }

        //int left = i;

        int j=n-1;
        while(arr[j] > b){
            j--;
        }

        //int right = j;

        return j-i+1;

    }

    public static void main(String[] args) {

        int[] arr = {1, 4, 2, 8, 5};

        int[][] queries = {
                {1, 4},
                {3, 6},
                {0, 10}
        };

        ArrayList<Integer> counts = countInRange(arr, queries);

        for(int count: counts){
            System.out.print(count+" ");
        }

        System.out.println();

        int[] arr2 = {10, 20, 30, 40, 50};

        int[][] queries2 = {
                {5, 15},
                {25, 45},
                {10, 50}
        };

        ArrayList<Integer> counts2 = countInRange(arr2, queries2);

        for(int count: counts2){
            System.out.print(count+" ");
        }
    }

    // Approach 2: Binary Search   ... optimised and efficient

    public int lowerBound(int[] arr , int a){
        int left = 0;
        int right = arr.length - 1;

        int index = -1;
        while(left <= right){
            int mid = left + (right - left) / 2;

            if(arr[mid] >= a){
                index = mid;
                right = mid - 1;
            }else{
                left = mid + 1;
            }
        }
        return index;
    }
    
    public int upperBound(int[] arr , int b){
        int left = 0;
        int right = arr.length - 1;

        int index = -1;
        while(left <= right){
            int mid = left + (right - left) / 2;

            if(arr[mid] <= b){
                index = mid;
                left = mid + 1;
            }else{
                right = mid - 1;
            }
        }
        return index;
    }

    public ArrayList<Integer> cntInRange(int[] arr, int[][] queries) {
        // code here
        Arrays.sort(arr);

        ArrayList<Integer> result = new ArrayList<>();
        for(int[] query : queries){
            int a = query[0];
            int b = query[1];

            int lowerIdx = lowerBound(arr , a);
            int upperIdx = upperBound(arr , b);
            if((lowerIdx == -1) || (upperIdx == -1)){
                result.add(0);
                continue;
            }
            int count = upperIdx - lowerIdx + 1;
            result.add(count);
        }
        return result;
    }
}
