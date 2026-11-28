package hashing;

import java.util.HashSet;
import java.util.Set;

/*
Input: s ="geeksforgeeks"
Output: "e"

Input: s ="hellogeeks"
Output: "l"

Input: s ="abc"
Output: "-1"
* */

public class FirstRepeated {

    static String firstRepChar(String s) {
        // code here

        String firstRep = "-1";

        Set<Character> set = new HashSet<>();

        for(int i = 0; i<s.length(); i++){
            char c = s.charAt(i);
            if(set.contains(c)){
                firstRep = String.valueOf(c);
                break;
            }
            set.add(c);
        }
        return firstRep;
    }

    public static char repeatedCharacter(String s) {

        Set<Character> set = new HashSet<>();

        for(int i=0; i<s.length(); i++){
            char key = s.charAt(i);
            if(set.contains(key))
                return key;
            else{
                set.add(key);
            }
        }
        return 'a'; //should not execute
    }

    public static void main(String[] args) {

        String s ="geeksforgeeks";

        String result = firstRepChar(s);

        char repeated = repeatedCharacter(s);

        System.out.println(result);

        System.out.println(repeated);

    }
}
