package array.math;

// LeetCode 1899. Merge Triplets to Form Target Triplet

/*
A triplet is an array of three integers.
You are given a 2D integer array triplets, where triplets[i] = [ai, bi, ci] describes the ith triplet.
You are also given an integer array target = [x, y, z] that describes the triplet you want to obtain.

To obtain target, you may apply the following operation on triplets any number of times (possibly zero):

Choose two indices (0-indexed) i and j (i != j) and update triplets[j] to become [max(ai, aj), max(bi, bj), max(ci, cj)].
For example, if triplets[i] = [2, 5, 3] and triplets[j] = [1, 7, 5], triplets[j] will be updated to [max(2, 1), max(5, 7), max(3, 5)] = [2, 7, 5].
Return true if it is possible to obtain the target triplet [x, y, z] as an element of triplets, or false otherwise.
* */

/*
Input: triplets = [[2,5,3],[2,3,4],[1,2,5],[5,2,3]], target = [5,5,5]
Output: true

Input: triplets = [[3,4,5],[4,5,6]], target = [3,2,5]
Output: false

Input: triplets = [[2,5,3],[1,8,4],[1,7,5]], target = [2,7,5]
Output: true
* */

public class TargetTriplet {

    public static void main(String[] args) {
        int[][] triplets = {
                {2,5,3},
                {2,3,4},
                {1,2,5},
                {5,2,3}};
        int[] target = {5,5,5};
        boolean found = mergeTriplets(triplets, target);
        System.out.println(found);
    }

    public static boolean mergeTriplets(int[][] triplets, int[] target) {
        int[] largestTriplet = new int[3];
        for(int[] triplet: triplets){
            if(triplet[0] <= target[0] && triplet[1] <= target[1] && triplet[2] <= target[2]){
                largestTriplet[0] = Math.max(triplet[0], largestTriplet[0]);
                largestTriplet[1] = Math.max(triplet[1], largestTriplet[1]);
                largestTriplet[2] = Math.max(triplet[2], largestTriplet[2]);
            }
        }
        return largestTriplet[0] == target[0] &&
                largestTriplet[1] == target[1] &&
                largestTriplet[2] == target[2];
    }
}
