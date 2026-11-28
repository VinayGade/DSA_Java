package array.math.string;

/*
LeetCode 151. Reverse Words in a String

Given an input string s, reverse the order of the words.
A word is defined as a sequence of non-space characters.
The words in s will be separated by at least one space.

Return a string of the words in reverse order concatenated by a single space.

Note that s may contain leading or trailing spaces or multiple spaces between two words.
The returned string should only have a single space separating the words.
Do not include any extra spaces.

Example 1:

Input: s = "the sky is blue"
Output: "blue is sky the"

Example 2:

Input: s = "  hello world  "
Output: "world hello"
Explanation: Your reversed string should not contain leading or trailing spaces.

Example 3:

Input: s = "a good   example"
Output: "example good a"
Explanation: You need to reduce multiple spaces between two words to a single space in the reversed string.
* */

public class ReverseWords {

    public static String reverseWords(String s) {
        StringBuilder sb = new StringBuilder();

        String[] arr = s.split("\\s+");
        int n = arr.length;

        for(int i=n-1; i>=0; i--){
            sb.append(arr[i]).append(" ");
        }

        return sb.toString().trim();
    }

    public static String reverseWordsSentence(String s) {

        s = s.trim();
        String[] arr = s.split("\\s+");
        StringBuilder reverse = new StringBuilder();
        int n = arr.length;

        for(int i=n-1; i>=0; i--){
            reverse.append(arr[i]);
            if(i > 0){
                reverse.append(" ");
            }
        }
        return reverse.toString();
    }

    public static void main(String[] args) {

        String s = "the sky is blue";
        String s2 = "Gajar Halawa";

        String reverse = reverseWords(s);

        String reverse2 = reverseWords(s2);

        System.out.println("Original String : " + s);
        System.out.println("Reverse of String : " + reverse);

        System.out.println("Original String : " + s2);
        System.out.println("Reverse of String : " + reverse2);
    }
}
