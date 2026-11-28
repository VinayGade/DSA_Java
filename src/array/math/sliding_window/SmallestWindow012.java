package array.math.sliding_window;

// Smallest window containing 0, 1 and 2

/*
Given a string s consisting only of the characters '0', '1' and '2',
 determine the length of the smallest substring that contains
  all three characters at least once.

If no such substring exists, return -1.

Input: s = "10212"
Output: 3
Explanation: The substring "102" is the shortest substring that contains
all three characters '0', '1', and '2', so the answer is 3.

Input: s = "12121"
Output: -1
Explanation: The character '0' is not present in the string,
so no substring can contain all three characters '0', '1', and '2'.
Hence, the answer is -1.
* */

public class SmallestWindow012 {

    public static int smallestSubstring(String s) {

        char[] arr = s.toCharArray();
        int n = arr.length;

        int[] count = new int[3]; // count[0], count[1], count[2]

        int i = 0, minLen = Integer.MAX_VALUE;

        for (int j = 0; j < n; j++) {
            count[(int)arr[j] - 48]++;    // unicode (0) = 48

            // Try shrinking window when valid
            while (count[0] > 0 && count[1] > 0 && count[2] > 0) {
                minLen = Math.min(minLen, j - i + 1);

                count[(int)arr[i] - 48]--;
                i++;
            }
        }

        return minLen == Integer.MAX_VALUE ? -1 : minLen;
    }

    public static void main(String[] args) {

        String s = "10212";

        int size = smallestSubstring(s);

        System.out.println("\nSmallest window containing 0, 1 and 2 is "+size);
    }
}
