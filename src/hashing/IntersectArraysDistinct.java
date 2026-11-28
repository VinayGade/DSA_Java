package hashing;

import java.util.HashMap;
import java.util.Map;

/*
Intersection of Arrays with Distinct

Given two unsorted integer arrays a[] and b[] each consisting of distinct elements,
the task is to return the count of elements in the intersection (or common elements)
of the two arrays.

Intersection of two arrays can be defined as the set containing distinct common elements
between the two arrays.

Input: a[] = [1, 2, 4, 3, 5, 6], b[] = [3, 4, 5, 6, 7]
Output: 4
Explanation: 3, 4, 5, and 6 are the elements in the intersection of two arrays.
* */
public class IntersectArraysDistinct {

    public static int intersectSize(int a[], int b[]) {

        Map<Integer, Boolean> map = new HashMap<>();

        for(int x: a){
            map.put(x, false);
        }

        for(int y: b){
            if(map.containsKey(y)){
                map.put(y, true);
            }
        }

        int intersection = 0;
        for(Map.Entry<Integer, Boolean> entry: map.entrySet()){
            boolean visited = entry.getValue();
            if(visited){
                intersection++;
            }
        }
        return intersection;
    }

    public static void main(String[] args) {
        int[] a = {20, 10, 30, 50, 40};
        int[] b = {15, 25, 30, 20, 35};

        int count = intersectSize(a, b);

        System.out.println(count);
    }
}
