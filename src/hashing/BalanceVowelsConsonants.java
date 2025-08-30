package hashing;

import java.util.HashMap;
import java.util.Map;

/*
Balancing Consonants and Vowels Ratio

You are given an array of strings arr[], where each arr[i] consists of lowercase alphabets.
You need to find the number of balanced strings in arr[] which can be formed by concatenate
 one or more contiguous strings of arr[].

 Input: arr[] = ["aeio", "aa", "bc", "ot", "cdbd"]
Output: 4
Explanation: arr[0..4], arr[1..2], arr[1..3], arr[3..3]
are the balanced substrings with equal consonants and vowels.

Input: arr[] = ["tz", "gfg", "ae"]
Output: 0
Explanation: There is no such balanced substring present in arr[]
with equal consonants and vowels.
* */

public class BalanceVowelsConsonants {

    boolean isVowel(char ch){
        return (ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u');
    }

    public int countBalanced(String[] arr) {

        int n = arr.length;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int sum = 0;
        int ans = 0;
        for(int i=0; i<n; i++){
            int curr = 0;
            String s = arr[i];
            for(int j = 0; j<s.length(); j++){
                char ch = s.charAt(j);
                if(isVowel(ch))
                    curr++;
                else
                    curr--;
            }
            sum+=curr;
            if(map.containsKey(sum))
                ans+=map.get(sum);
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        return ans;
    }

    public static void main(String[] args) {

        BalanceVowelsConsonants obj = new BalanceVowelsConsonants();

        String[] arr = {"aeio", "aa", "bc", "ot", "cdbd"};

        int count = obj.countBalanced(arr);

        System.out.println(count);
    }
}
