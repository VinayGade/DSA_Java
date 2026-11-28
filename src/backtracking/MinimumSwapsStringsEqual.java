package backtracking;

// Minimum Swaps To Make Two Strings Equal

/*
You are given two strings, ‘s1’ and ‘s2’, each of length ‘N’.
 The strings ‘s1’ and ‘s2’ are anagrams (i.e., they contain the same characters).
 You can swap the position of any two characters in ‘s1’ any number of times.
  The task is to find the minimum number of swaps we need to perform to make ‘s1’ equal to ‘s2’.

  Example :
s1 = “bac”, s2 = “acb”, n = 3

We need to perform at least two swaps to make ‘s1 = s2’:
1. Swap ‘b’ and ‘a’, so:
    s1 = “abc”
2. Swap ‘b’ and ‘c’, so:
    s1 = “acb”
So, the answer is ‘2’.

Constraints :
1 <= T <= 1
1 <= N <= 20

Values in string ‘s1’ and ‘s2’ = {‘a’, ‘b’, ‘c’, ‘d’, ‘e’, ‘f’}.
‘s1’ is an anagram of ‘s2’.

Sample input 1 :
2
4
dabc
abcd
5
abaac
acaab
Sample output 1 :
3
1
Explanation Of Sample Input 1 :
Test Case 1:
s1 = “dabc”, s2 = “abcd”, n = 4

We need to perform at least three swaps to make ‘s1 = s2’:
1. Swap ‘d’ and ‘a’, so:
    s1 = “adbc”
2. Swap ‘d’ and ‘b’, so:
    s1 = “abdc”
3. Swap ‘d’ and ‘c’, so:
    s1 = “abcd”
So, the answer is ‘3’.

Test Case 2:
s1 = “abaac”, s2 = “acaab”, n = 5

We need to perform at least one swap to make ‘s1 = s2’:
1. Swap ‘b’ and ‘c’, so:
    s1 = “acaab”
So, the answer is ‘1’.
Sample Input 2 :
2
3
fde
def
4
babc
abcb
Sample Output 2 :
2
2
*/

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

public class MinimumSwapsStringsEqual {

    public static int minSwapsToMakeEqual(String str1, String str2, int n) {

        char[] s1 = str1.toCharArray();
        char[] s2 = str2.toCharArray();

        return minSwaps(s1, s2, 0);
    }

    private static int minSwaps(char[] s1, char[] s2, int idx) {

        // Skip already matched positions
        while (idx < s1.length && s1[idx] == s2[idx]) {
            idx++;
        }

        // Base Case
        if (idx == s1.length) {
            return 0;
        }

        int minResult = Integer.MAX_VALUE;

        for (int j = idx + 1; j < s1.length; j++) {

            // Only useful swaps
            if (s1[j] == s2[idx] && s1[j] != s2[j]) {

                // Swap
                swap(s1, idx, j);

                // Recurse
                int res = 1 + minSwaps(s1, s2, idx + 1);

                minResult = Math.min(minResult, res);

                // Backtrack
                swap(s1, idx, j);

                // Strong pruning:
                // perfect mutual correction
                if (s1[idx] == s2[j]) {
                    break;
                }
            }
        }

        return minResult;
    }

    private static void swap(char[] arr, int i, int j) {

        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {

        String s1 = "abaac";
        String s2 = "acaab";
        int n = s1.length();

        int swaps = minSwapsToMakeEqual(s1, s2, n);

        System.out.println(swaps);
    }

    // Approach 2 : BFS

    /*
BFS on String States

This is the classic solution used in problems like:

Minimum swaps to transform string
K-Similar Strings

Idea:

Each state = current string
Each edge = one swap
BFS guarantees minimum swaps

At each step:

Find first mismatch index i
Swap s[i] with a later character that fixes mismatch
Push new state into queue
    * */
    public static int minSwapsToMakeStringsEqual(String s1, String s2, int n) {

        if (s1.equals(s2)) {
            return 0;
        }

        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.offer(s1);
        visited.add(s1);

        int swaps = 0;

        while (!queue.isEmpty()) {

            int size = queue.size();

            while (size-- > 0) {

                String curr = queue.poll();

                if (curr.equals(s2)) {
                    return swaps;
                }

                int i = 0;

                // Find first mismatch
                while (i < n && curr.charAt(i) == s2.charAt(i)) {
                    i++;
                }

                char[] arr = curr.toCharArray();

                for (int j = i + 1; j < n; j++) {

                    // Useful swap only
                    if (arr[j] == s2.charAt(i) &&
                            arr[j] != s2.charAt(j)) {

                        swap(arr, i, j);

                        String next = new String(arr);

                        if (!visited.contains(next)) {
                            visited.add(next);
                            queue.offer(next);
                        }

                        swap(arr, i, j);
                    }
                }
            }

            swaps++;
        }

        return -1;
    }
}
