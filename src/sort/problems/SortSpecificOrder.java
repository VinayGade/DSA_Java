package sort.problems;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//Sort in specific order

/*
Given an array arr[] of positive integers.
Your have to sort them so that the first part of the array contains odd numbers
sorted in descending order, and
the rest of the portion contains even numbers sorted in ascending order.

Input: arr[] = [1, 2, 3, 5, 4, 7, 10]
Output: [7, 5, 3, 1, 2, 4, 10]

Explanation: 7, 5, 3, 1 are odd numbers in descending order and
2, 4, 10 are even numbers in ascending order.
* */

public class SortSpecificOrder {

    static void sortIt(int[] arr) {

        int n = arr.length;

        List<Integer> odds = new ArrayList<>();
        List<Integer> evens = new ArrayList<>();

        for(int x: arr){
            if(x % 2 == 0){
                evens.add(x);
            }else{
                odds.add(x);
            }
        }

        Collections.sort(evens);

        odds.sort((x, y) -> y - x);

        int m = odds.size();

        int i = 0;

        while(i<m){
            arr[i] = odds.get(i);
            i++;
        }

        for(int y: evens){
            arr[i] = y;
            i++;
        }
    }

    public static void main(String[] args) {

        int[] arr = {0, 4, 5, 3, 7, 2, 1};

        sortIt(arr);

        for(int x: arr){
            System.out.print(x+ " ");
        }
    }
}
