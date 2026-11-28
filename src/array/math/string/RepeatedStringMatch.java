package array.math.string;

/*
Repeated String Match

You are given two strings, A and B, consisting of lowercase English letters.
Your task is to find the minimum number of times string A must be repeated such that B
becomes a substring of the repeated string. If it is impossible for B to be a substring
of the repeated string, print -1.

For example, if A = "abc" and B = "cab", repeating A twice gives "abcabc"
which contains "cab" as a substring. So, the answer is 2.

input:
2
abcd
cdabcdab
a
aa

output:
3
2

Test case 1: Repeating "abcd" 3 times gives "abcdabcdabcd",
 which contains "cdabcdab" as a substring.

 Test case 2: Repeating "a" 2 times gives "aa", which contains "aa" as a substring.
* */

public class RepeatedStringMatch {

    static int repeatedStringMatch(String A, String B) {
        StringBuilder sb = new StringBuilder(A);
        int count = 1;

        // Keep repeating until A's repeated string is at least as long as B
        while (sb.length() < B.length()) {
            sb.append(A);
            count++;
        }

        // Check if B is a substring of the current repeated A
        if (sb.indexOf(B) != -1)
            return count;

        // Append once more to handle cases where B spans across repeats
        sb.append(A);
        count++;

        if (sb.indexOf(B) != -1)
            return count;

        // If still not found, impossible
        return -1;
    }

    public static void main(String[] args) {

        String a = "abcd";
        String b = "cdabcdab";

        int count = repeatedStringMatch(a, b);

        System.out.print(count);
    }
}
