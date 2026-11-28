package array.math.two_pointers;

// LC 2193. Minimum Number of Moves to Make Palindrome

/*

You are given a string s consisting only of lowercase English letters.
In one move, you can select any two adjacent characters of s and swap them.
Return the minimum number of moves needed to make s a palindrome.
Note that the input will be generated such that s can always be converted to a palindrome.

Input: s = "aabb"
Output: 2
Explanation:
We can obtain two palindromes from s, "abba" and "baab".
- We can obtain "abba" from s in 2 moves: "aabb" -> "abab" -> "abba".
- We can obtain "baab" from s in 2 moves: "aabb" -> "abab" -> "baab".
Thus, the minimum number of moves needed to make s a palindrome is 2.

Input: s = "letelt"
Output: 2
Explanation:
One of the palindromes we can obtain from s in 2 moves is "lettel".
One of the ways we can obtain it is "letelt" -> "letetl" -> "lettel".
Other palindromes such as "tleelt" can also be obtained in 2 moves.
It can be shown that it is not possible to obtain a palindrome in less than 2 moves.

Constraints:

1 <= s.length <= 2000
s consists only of lowercase English letters.
s can be converted to a palindrome using a finite number of moves.

* */
public class MinimumMovesPalindrome {

    public static int minMovesToMakePalindrome(String s) {

        char[] arr = s.toCharArray();
        int n = arr.length;

        // Step 1: Check feasibility
        if (!canFormPalindrome(arr))
            return -1;

        int swaps = 0;
        int i = 0, j = n - 1;

        while (i < j) {

            if (arr[i] == arr[j]) {
                i++;
                j--;
                continue;
            }

            int k = j;

            // find matching char for arr[i]
            while (k > i && arr[k] != arr[i]) {
                k--;
            }

            if (k == i) {
                // no match → middle character case
                swap(arr, i, i + 1);
                swaps++;
            } else {
                // bring arr[k] to position j
                while (k < j) {
                    swap(arr, k, k + 1);
                    swaps++;
                    k++;
                }
                i++;
                j--;
            }
        }
        return swaps;
    }

    private static boolean canFormPalindrome(char[] arr) {
        int[] freq = new int[256];

        for (char c : arr)
            freq[c]++;

        int odd = 0;
        for (int f : freq) {
            if (f % 2 != 0)
                odd++;
        }

        return odd <= 1;
    }

    private static void swap(char[] arr, int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // approach 2 : 2 pointers

    public int minimumMovesToMakePalindrome(String s) {

        int ans = 0;
        int start = 0, end = s.length() - 1;
        char ch[] = s.toCharArray();

        while (start < end) {

            int r = end;

            if (ch[start] == ch[end]) {
                start++;
                end--;
                continue;
            }

            while (ch[start] != ch[r]) {
                r--; //--> Move r until it's not match with start
            }

            if (start == r)
            {
                swap(ch, r, r + 1);
                ans++; //if r == start that means we check entire string between end and start but we not found ch[start] = ch[r] so simply swap r with r+1;

            } else {
                while (r < end) { //we found ch[start] = ch[r] swap until r reach end
                    swap(ch, r, r + 1);
                    ans++;
                    r++;
                }
            }
        }

        return ans;

    }

    public static void main(String[] args) {

        String s = "letelt";
        int moves = minMovesToMakePalindrome(s);
        System.out.println("Minimum number of moves to make palindrome = "+ moves);
    }
}
