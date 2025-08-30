package array.math.two_pointers;

import java.util.ArrayList;

/*
Intersection of two sorted arrays

Given two sorted arrays arr1[] and arr2[]. Your task is to return the intersection of both arrays.
Intersection of two arrays is said to be elements that are common in both arrays.
The intersection should not count duplicate elements.

Note: If there is no intersection then return an empty array.

Input: arr1[] = [1, 2, 3, 4], arr2[] = [2, 4, 6, 7, 8]
Output: [2, 4]
Explanation: 2 and 4 are only common elements in both the arrays.

Input: arr1[] = [1, 2, 2, 3, 4], arr2[] = [2, 2, 4, 6, 7, 8]
Output: [2, 4]
Explanation: 2 and 4 are the only common elements.

Input: arr1[] = [1, 2], arr2[] = [3, 4]
Output: []
Explanation: No common elements.
* */

public class Intersection {

    static ArrayList<Integer> intersection(int arr1[], int arr2[]) {

        ArrayList<Integer> intersect = new ArrayList<>();

        // 2 - pointers
        int i = 0;
        int j = 0;

        int n = arr1.length;
        int m = arr2.length;

        while(i<n && j<m){

            if(arr1[i] == arr2[j]){
                if(intersect.isEmpty() || (intersect.get(intersect.size() - 1) != arr1[i])){
                    intersect.add(arr1[i]);
                }
                i++;
                j++;
            }else if(arr1[i] < arr2[j]){
                i++;
            }else{
                j++;
            }
        }
        return intersect;
    }

    public static void main(String[] args) {

        int arr1[] = {1, 2, 2, 3, 4};
        int arr2[] = {2, 2, 4, 6, 7, 8};

        ArrayList<Integer> intersect = intersection(arr1, arr2);

        for(int x: intersect){
            System.out.print(x + " ");
        }
    }
}
