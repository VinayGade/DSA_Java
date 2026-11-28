package array.math.string;

import java.util.Scanner;

/*
Correct Sentence :

Chef knows about two languages spoken in Chefland, but he is not proficient in any of them.
The first language contains lowercase English letters between 'a' and 'm'.
second language contains only uppercase English letters between 'N' and 'Z'.
Due to Chef's limited vocabulary, he sometimes mixes the languages when forming a sentence
different words may come from different languages.
Determine whether it could be a sentence formed by Chef?
if it contains only the characters from the two given languages and
 each word contains only characters from a single language.

input:
3
1 aN
2 ab NO
3 A N D

output:
NO
YES
NO
* */
public class CorrectSentence {

    public static void main(String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();
        int[] a = new int[t];

        for (int i = 0; i < t; i++) {
            int n = scanner.nextInt();

            String[] words = new String[n];

            for (int j = 0; j < n; j++) {
                words[j] = scanner.next();
            }
            String result = isCorrect(words) ? "YES" : "NO";

            //String result = isCorrectSentence(words, n) ? "YES" : "NO";

            System.out.println(result);
        }
    }

    public static boolean isCorrect(String[] words) {

        for (String word: words) {
            char[] w = word.toCharArray();
            int n = w.length;
            boolean l = isLower(w[0]); // word => lowercase
            boolean u = isUpper(w[0]); // word => uppercase
            for (int i = 0; i < n; i++) {
                if (l) {
                    if (!isLower(w[i]))
                        return false;
                } else {
                    if (!isUpper(w[i]))
                        return false;
                }
            }
        }
        return true;
    }

    static boolean isLower(char c) {
        return c >= 'a' && c <= 'm';
    }

    static boolean isUpper(char c) {
        return c >= 'N' && c <= 'Z';
    }

    //optimised approach

    static boolean isCorrectSentence(String[] words, int n) {

        boolean isValid = true;

        for (int i = 0; i < n; i++) {
            String s = words[i];
            boolean lower = false;
            boolean upper = false;

            for (int j = 0; j < s.length(); j++) {
                char c = s.charAt(j);
                if (c >= 'a' && c <= 'm') {
                    lower = true;
                } else if (c >= 'N' && c <= 'Z') {
                    upper = true;
                } else {
                    isValid = false;
                    break;
                }
                if (lower && upper) {
                    isValid = false;
                    break;
                }
            }
            if (!isValid)
                break;
        }
        return isValid;
    }
}
