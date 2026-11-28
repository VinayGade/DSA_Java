package hashing;

import java.util.LinkedHashMap;
import java.util.Map;

/*
Minimum indexed character

Given a string s1 and another string s2.
Find the minimum index of the character in s1 that is also present in s2.
if no character common in both then return -1.

Input: s1 = "geeksforgeeks", s2 = "set"
Output: 1
Explanation: 'e' is the character which is present in given s1 "geeksforgeeks" and
is also present in s2 "set". Minimum index of e is 1.

Input: s1 = "adcffaet", s2 = "onkl"
Output: -1
Explanation: There are none of the characters which is common in s1 and s2.
*/

public class MinIndexCharacter {

    public static int minIndexChar(String s1, String s2) {

        int n = s1.length();
        int m = s2.length();

        int index = -1;

        Map<Character, Integer> map1 = findMinIndex(s1, n);

        Map<Character, Integer> map2 = findMinIndex(s2, m);

        for(Map.Entry<Character, Integer> entry: map1.entrySet()){

            char key = entry.getKey();
            int i = entry.getValue();

            if(map2.containsKey(key)){

                index = i;
                break;
            }
        }

        return index;
    }

    static Map<Character, Integer> findMinIndex(String s, int n){

        Map<Character, Integer> minIndex = new LinkedHashMap<>();

        for(int i=0; i<n; i++){
            char key = s.charAt(i);

            if(!minIndex.containsKey(key)){
                minIndex.put(key, i);
            }
        }

        return minIndex;
    }
}
