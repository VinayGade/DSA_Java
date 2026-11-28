package array.math.string;

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

// Interleaving String

/*
Given three strings s1, s2, and s3, write a recursive function to determine
if s3 can be obtained by interleaving s1 and s2.
An interleaving of two strings s1 and s2 is a configuration
where they are merged in such a way that maintains
the left-to-right order of characters from each string.

Input:
abc
def
adbcef

Output:
True

Explanation:
s3 = s1[0] + s2[0] + s1[1] + s1[2] + s2[1] + s2[2]
* */

public class InterleavingString {

    //Approach 1 : Using Set

    static boolean isInterleaved(String s1, String s2, String s3){
        int n1 = s1.length();
        int n2 = s2.length();
        int n3 = s3.length();

        Set<Character> set1 = findSet(s1.toCharArray());
        Set<Character> set2 = findSet(s2.toCharArray());

        int i = 0; // upto n1
        int j = 0; // upto n2

        int k = 0; // upto n3

        while(k < n3){
            char ch = s3.charAt(k);
            if(!set1.isEmpty() && set1.contains(ch) && i < n1){
                i++;
                set1.remove(ch);
            }else if(!set2.isEmpty() && set2.contains(ch) && j < n2){
                j++;
                set2.remove(ch);
            }else{
                continue;
            }
            k++;
        }

        return set1.isEmpty() && set2.isEmpty() && k == n3;
    }

    static Set<Character> findSet(char[] arr) {
        Set<Character> set = new LinkedHashSet<>();
        for(char c: arr){
            set.add(c);
        }
        return set;
    }

    // Approach 2 : Using Recursion

    static boolean isInterleave(String s1, String s2, String s3){

        // Base case: if all strings are empty, return true
        if (s1.isEmpty() && s2.isEmpty() && s3.isEmpty()) {
            return true;
        }

        // If s3 is empty but either s1 or s2 is not, return false
        if (s3.isEmpty()) {
            return false;
        }

        // Recursive cases
        if (!s1.isEmpty() && s1.charAt(0) == s3.charAt(0)) {
            if (isInterleave(s1.substring(1), s2, s3.substring(1))) {
                return true;
            }
        }

        if (!s2.isEmpty() && s2.charAt(0) == s3.charAt(0)) {
            return isInterleave(s1, s2.substring(1), s3.substring(1));
        }

        return false;
    }

    public static void main(String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);

        String s1 = scanner.next();
        String s2 = scanner.next();
        String s3 = scanner.next();

        String result = isInterleaved(s1, s2, s3) ? "True" : "False";

        System.out.println(result);
    }
}
