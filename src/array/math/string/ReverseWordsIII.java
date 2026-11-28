package array.math.string;

/*
LeetCode 557. Reverse Words in a String III

Given a string s, reverse the order of characters in each word within a sentence
 while still preserving whitespace and initial word order.

 Example 1:

Input: s = "Let's take LeetCode contest"
Output: "s'teL ekat edoCteeL tsetnoc"
Example 2:

Input: s = "Mr Ding"
Output: "rM gniD"

Constraints:

1 <= s.length <= 5 * 104
s contains printable ASCII characters.
s does not contain any leading or trailing spaces.
There is at least one word in s.
All the words in s are separated by a single space.

* */

public class ReverseWordsIII {

    public static String reverseWords(String s) {

        StringBuilder reversedSentence = new StringBuilder();

        String[] words = s.split(" ");

        int n = words.length;

        int i = 0;
        while(i < n){
            StringBuilder str = new StringBuilder(words[i]);
            str.reverse();
            reversedSentence.append(str).append(" ");
            //reversedSentence.append(" ");
            i++;
        }
        //String result = reversedSentence.toString();
        return reversedSentence.toString().trim();
    }

    public static void main(String[] args) {
        String s = "Let's take LeetCode contest";
        String reverse = reverseWords(s);

        System.out.println(s);
        System.out.println(reverse);
    }
}
