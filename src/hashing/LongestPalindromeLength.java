package hashing;

import java.util.HashMap;
import java.util.Map;

/*
Length of Longest Palindrome

Given a string s which consists of lowercase latin letters,
return the length of the longest palindrome that can be built with those letters.

input: aabdcd
output: 5

Longest possible palindromic strings: adbda, adcda, dabad, dacad

input: bbd
output: 3

Longest palindromic string: bdb
* */

public class LongestPalindromeLength {

    public static int longestPalindromeLength(String s) {
    /*
    property :

    Palindrome can be even or odd in length;.

    let n = | palindrome |
    if n is odd
        palindrome must contain a single character that has odd frequency

    else
        frequency of every single character must be even.
    */

        int n = s.length();

        int length = 0;

        boolean flag = false;

        Map<Character, Integer> map = findFrequency(s, n);

        for(Map.Entry<Character, Integer> entry: map.entrySet()){
            char c = entry.getKey();
            int f = entry.getValue();
            if( f % 2 == 0){
                length += f;
            }else{
                length += f-1;
                flag = true;
            }
        }
        if(flag)
            length++;
        return length;
    }

    static Map<Character, Integer> findFrequency(String s, int n){

        Map<Character, Integer> map = new HashMap<>();

        for(int i=0; i<n; i++){
            char c = s.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        return map;
    }

    public static int findLongestPalindromeLength(String s) {
        int length = 0;
        boolean oddFound = false;

        int n = s.length();
        Map<Character, Integer> map = findFrequency(s, n);

        for (int count : map.values()) {
            if (count % 2 == 0) {
                length += count;
            } else {
                length += count - 1;
                oddFound = true;
            }
        }
        if (oddFound) {
            length += 1;
        }
        return length;
    }

    public static void main(String[] args) {

        String s = "aabdcd";

        int length = longestPalindromeLength(s);

        System.out.print(length);
    }
}
