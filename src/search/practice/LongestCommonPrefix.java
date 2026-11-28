package search.practice;

// LeetCode 14:
/*
Write a function to find the longest common prefix string amongst an array of strings.
If there is no common prefix, return an empty string "".

Example 1:

Input: strs = ["flower","flow","flight"]
Output: "fl"
Example 2:

Input: strs = ["dog","racecar","car"]
Output: ""
* */
public class LongestCommonPrefix {

    public static String longestCommonPrefix(String[] strings) {
        int n = strings.length;
        return longestCommonPrefix(strings, 0, (n-1));
    }

    static String longestCommonPrefix(String S[], int low, int high) {
        if (low == high) {
            return (S[low]);
        }

        if (high > low) {
            int mid = low + (high - low) / 2;

            String str1 = longestCommonPrefix(S, low, mid);
            String str2 = longestCommonPrefix(S, mid + 1, high);

            return commonPrefixUtil(str1, str2);
        }
        return null;
    }

    // Divide and Conquer
    static String commonPrefixUtil(String str1, String str2) {
        StringBuilder result = new StringBuilder();
        int n1 = str1.length(), n2 = str2.length();

        for (int i = 0, j = 0; i <= n1 - 1 && j <= n2 - 1; i++, j++) {
            if (str1.charAt(i) != str2.charAt(j)) {
                break;
            }
            result.append(str1.charAt(i));
        }
        return (result.toString());
    }

    public static void main(String[] args) {

        String[] strings = {"interspecies", "interstellar", "interstate"};

        String lcp = longestCommonPrefix(strings);

        System.out.print(lcp);
    }
}
