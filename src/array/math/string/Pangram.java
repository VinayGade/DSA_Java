package array.math.string;

import java.util.HashSet;
import java.util.Set;

/*
LeetCode 1832. Check if the Sentence Is Pangram

A pangram is a sentence where every letter of the English alphabet appears at least once.

Given a string sentence containing only lowercase English letters, return true if sentence
is a pangram, or false otherwise.

Example 1:

Input: sentence = "thequickbrownfoxjumpsoverthelazydog"
Output: true
Explanation: sentence contains at least one of every letter of the English alphabet.
Example 2:

Input: sentence = "leetcode"
Output: false

* */
public class Pangram {

    public static boolean checkIfPangram(String sentence) {
        boolean[] chars = new boolean[26];
        for(int i=0; i<sentence.length(); i++){
            chars[sentence.charAt(i) - 'a'] = true; // ascii
        }
        for(boolean flag: chars){
            if(!flag){
                return false;
            }
        }
        return true;
    }

    public static boolean isPangram(String sentence) {
        Set<Character> set = new HashSet<>();
        for(int i=0; i<sentence.length(); i++){
            set.add(sentence.charAt(i));
        }
        return set.size()==26;
    }

    static boolean validatePangram(String sentence){

        sentence = "quick brown fox jumps over the lazy dog";

        int n = sentence.length();

        boolean[] visited = new boolean[26];

        for(int i=0; i<n; i++){
            int index = sentence.charAt(i) - 'a';
            visited[index] = true;
        }

        for(boolean flag: visited) {
            if (!flag) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        String sentence = "leetcode";
        System.out.println(sentence+" is Pangram ? "+ isPangram(sentence));

        sentence = "thequickbrownfoxjumpsoverthelazydog";
        System.out.println(sentence+" is Pangram ? "+ checkIfPangram(sentence));

        String s = "Bawds jog, flick quartz, vex nymph";
        boolean result = checkPangram(s);
        System.out.println(s+" is Pangram ? "+ result);
    }

    public static boolean checkPangram(String s) {

        int n = s.length();

        if(n < 26)
            return false;

        s = s.toLowerCase();

        Set<Character> characters = new HashSet<>();

        for(int i = 0; i < n; i++){
            char c = s.charAt(i);

            if(c >= 'a' && c <= 'z'){
                characters.add(c);
            }
        }

        if(characters.size() < 26)
            return false;
        else
            return true;
    }
}
