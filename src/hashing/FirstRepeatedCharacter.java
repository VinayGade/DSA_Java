package hashing;

/*
Repeating Character

Given a string s, return the index of the first character that appears more than once in
the string. If there is no repeated character, return -1.

Input: s = "geeksforgeeks"
Output: 0
Explanation: We see that both 'e' and 'g' repeat as we move from left to right.
But the leftmost is 'g' so we return leftmost index of 'g' that is 0.

Input: s = "abcd"
Output: -1
Explanation: No character repeats so we return -1.

* */

import java.util.*;

public class FirstRepeatedCharacter {

    public static int repeatedCharacter(String s) {

        char[] arr = s.toCharArray();
        //int repeatedIndex = -1;

        int repeatedIndex = Integer.MAX_VALUE;
        Map<Character, List<Integer>> charIndexMap = new HashMap<>();

        for(int i=0; i<arr.length; i++){
            if(charIndexMap.containsKey(arr[i])){
                /*
                List<Integer> indexes = charIndexMap.get(arr[i]);
                indexes.add(i);
                charIndexMap.put(arr[i], indexes);
                */
                charIndexMap.get(arr[i]).add(i);
            }else{
                List<Integer> indexes = new ArrayList<>();
                indexes.add(i);
                charIndexMap.put(arr[i], indexes);
            }
        }
        for(Map.Entry<Character, List<Integer>> entry: charIndexMap.entrySet()){
            List<Integer> indexes = entry.getValue();
            if(indexes.size() > 1){
                int firstIndex = indexes.get(0);
                //if(repeatedIndex!=(-1)){
                    repeatedIndex = Math.min(repeatedIndex, firstIndex);
                    //break;
                /*
                }else {
                    repeatedIndex = firstIndex;
                }*/
            }
        }
        return (repeatedIndex == Integer.MAX_VALUE) ? -1: repeatedIndex;
    }

    public static int repeatingCharacter(String s) {
        Set<Character> seen = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            if (seen.contains(s.charAt(i))) {
                return i;
            }
            seen.add(s.charAt(i));
        }
        return -1;
    }

    public static void main(String[] args) {

        String s = "geeksforgeeks";
        int index = repeatedCharacter(s);
        System.out.print(index);
    }
}
