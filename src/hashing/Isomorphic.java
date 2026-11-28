package hashing;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

// LeetCode 205. Isomorphic Strings

/*
Given two strings s1 and s2 consisting of only lowercase English letters and of equal length,
 check if these two strings are isomorphic to each other.

 If the characters in s1 can be changed to get s2, then two strings, s1 and s2 are isomorphic.
  A character must be completely swapped out for another character while maintaining the order
  of the characters.
  A character may map to itself, but no two characters may map to the same character.

Input: s1 = "abc", s2 = "xxz"
Output: false
Explanation: Two different characters 'a' and 'b' in s1 maps with same character 'x' in s2.

Input: s1 = "aab", s2 = "xyz"
Output: false
Explanation: Same character 'a' in s1 maps to two different characters 'x' and 'y' in s2.

Input: s1="egg", s2="add"
Output: true
* */
public class Isomorphic {

    public static void main(String[] args) {

        String s = "egg";
        String t = "add";

        String isomorphic = areIsomorphic(s,  t)? "YES" : "NO";
        System.out.println("String "+s+" and "+t+ " are isomorphic ? "+isomorphic);
    }

    static boolean areIsomorphic(String s1, String s2) {

        Map<Character, Integer> map1 = new HashMap<>();
        Map<Character, Integer> map2 = new HashMap<>();

        for(int i=0; i<s1.length(); ++i){

            /*
            if character is not seen before store its first occurence index
            */

            if(!map1.containsKey(s1.charAt(i))){
                map1.put(s1.charAt(i), i);
            }

            if(!map2.containsKey(s2.charAt(i))){
                map2.put(s2.charAt(i), i);
            }

            // check if first occurencee index match

            if(!map1.get(s1.charAt(i)).equals(map2.get(s2.charAt(i)))){
                return false;
            }
        }
        return true;
    }

    //approach 2:(incorrect): find frequencies
    public static boolean isIsomorphic(String s, String t) {
        LinkedHashMap<Character, Integer> charFrequencyS = characterFrequency(s);
        LinkedHashMap<Character, Integer> charFrequencyT = characterFrequency(t);
        return charFrequencyS.values().equals(charFrequencyT.values());
    }

    private static LinkedHashMap<Character, Integer> characterFrequency(String string){

        LinkedHashMap<Character, Integer> charFrequency = new LinkedHashMap<>();
        for(char ch:  string.toCharArray())
            charFrequency.put(ch, charFrequency.getOrDefault(ch, 0) + 1);

        return charFrequency;
    }

    // Codechef's Approach: one-to-one character mapping between the two strings.
    public static boolean isIsomorphicStr(String s, String t) {
        if (s.length() != t.length())
            return false;

        Map < Character, Character > mapST = new HashMap < > ();
        Map < Character, Character > mapTS = new HashMap < > ();

        for (int i = 0; i < s.length(); i++) {
            char c1 = s.charAt(i);
            char c2 = t.charAt(i);

            // Check mapping from s -> t
            if (mapST.containsKey(c1)) {
                if (mapST.get(c1) != c2)
                    return false;
            } else {
                mapST.put(c1, c2);
            }

            // Check mapping from t -> s
            if (mapTS.containsKey(c2)) {
                if (mapTS.get(c2) != c1)
                    return false;
            } else {
                mapTS.put(c2, c1);
            }
        }
        return true;
    }

    // approach 3: arrays
    public boolean isIsomorphicStrings(String s, String t) {

        int map1[]=new int[200];
        int map2[]=new int[200];

        if(s.length()!=t.length())
            return false;


        for(int i=0;i<s.length();i++)
        {
            if(map1[s.charAt(i)]!=map2[t.charAt(i)])
                return false;

            map1[s.charAt(i)]=i+1;
            map2[t.charAt(i)]=i+1;
        }
        return true;
    }

    //approach 4: using only 1 HashMap
    public boolean isIsomorphicString(String s, String t) {

        if(s.length() != t.length())
            return false;

        HashMap<Character,Character> map = new HashMap<>();

        for(int i=0;i<s.length();i++) {
            // if contains key but with different value
            if(map.containsKey(s.charAt(i))) {
                if(!map.get(s.charAt(i)).equals(t.charAt(i))) {
                    return false;
                }
            }else{
                // contains value with different key
                if(map.containsValue(t.charAt(i))) {
                    return false;
                }
                map.put(s.charAt(i),t.charAt(i));
            }
        }
        return true;
    }

}
