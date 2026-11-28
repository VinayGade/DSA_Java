package array.math.prefix_sum;

import java.util.ArrayList;
import java.util.List;

// Search for Subarray

/*
You are given two integer arrays a[] and b[].
Return all the starting indexes of all the occurences of b[] as a subarray in a[].

Input: a[] = [2, 4, 1, 0, 4, 1, 1], b[] = [4, 1]
Output: [1, 4]
Explanation: b[] occurs as a subarray in a[] from index 1 to 2 and from index 4 to 5.

Input: a[] = [2, 4, 1, 0, 0, 3], b[] = [0]
Output: [3, 4]
Explanation: b[] occurs as a subarray in a[] from index 3 to 3 and from index 4 to 4.

Input: a[] = [1, 3, 5, 3, 0], b[] = [1, 3, 0]
Output: []
Explanation: There is no subarray occurs as b[] in a[]

Constraints:

1 ≤ a.size() ≤ 10^6
1 ≤ b.size() ≤ a.size()
0 ≤ b[i], a[i] ≤ 10^4

* */

public class SubArraySearch {

    // Brute-Force Approach

    public ArrayList<Integer> search(int[] a, int[] b) {

        ArrayList<Integer> occurences = new ArrayList<>();

        // Sliding Window

        int n = a.length;
        int m = b.length;

        if(m == 0 || m > n)
            return occurences;

        int last = n-m;

        for(int i=0; i<=last; i++){

            boolean match = true;

            // check if subarray starting at i matches with b
            for(int j=0; j<m; j++){
                if(a[i+j] != b[j]){
                    match = false;
                    break;
                }
            }

            if(match)
                occurences.add(i);
        }
        return occurences;
    }

    // Efficient Approach: KMP Pattern Matching

    /**
     * Finds all starting indices of pattern[] in text[] using KMP algorithm.
     * Time Complexity: O(N + M)
     * Space Complexity: O(M)
     */
    public static List<Integer> findOccurrences(int[] text, int[] pattern) {
        List<Integer> foundIndices = new ArrayList<>();

        int n = text.length;
        int m = pattern.length;

        if (m == 0 || n < m) {
            return foundIndices;
        }

        int[] lps = computeLPSArray(pattern);
        int i = 0; // textIndex
        int j = 0; // patternIndex

        while (i < n) {
            if (pattern[j] == text[i]) {
                i++;
                j++;
            }
            if (j == m) {
                // Match found!
                foundIndices.add(i - j);
                // Reset patternIndex using LPS to look for next match
                j = lps[j - 1];
            } else if (i < text.length && pattern[j] != text[i]) {
                // Mismatch after patternIndex matches
                if (j != 0)
                    j = lps[j - 1];
                else
                    i++;
            }
        }
        return foundIndices;
    }

    /**
     * Precomputes the Longest Prefix Suffix (LPS) array.
     * lps[i] = the length of the longest proper prefix of pattern[0...i]
     * which is also a suffix of pattern[0...i].
     */
    private static int[] computeLPSArray(int[] pattern) {
        int[] lps = new int[pattern.length];
        int length = 0; // length of the previous longest prefix suffix
        int i = 1;

        while (i < pattern.length) {
            if (pattern[i] == pattern[length]) {
                length++;
                lps[i] = length;
                i++;
            } else {
                if (length != 0) {
                    length = lps[length - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }

    public static void main(String[] args) {
        int[] text = {2, 4, 1, 0, 4, 1, 1};
        int[] pattern = {4, 1};

        List<Integer> result = findOccurrences(text, pattern);
        System.out.println("Subarray found at indices: " + result);
    }
}
