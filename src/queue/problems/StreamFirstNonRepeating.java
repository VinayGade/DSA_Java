package queue.problems;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

// Stream First Non-repeating

/*

Given a string s consisting of only lowercase alphabets,
for each index i in the string (0 ≤ i < n),
find the first non-repeating character in the prefix s[0..i].
If no such character exists, use '#'.

Input: s = "aabc"
Output: a#bb
Explanation:
At i=0 ("a"): First non-repeating character is 'a'.
At i=1 ("aa"): No non-repeating character, so '#'.
At i=2 ("aab"): First non-repeating character is 'b'.
At i=3 ("aabc"): Non-repeating characters are 'b' and 'c'; 'b' appeared first, so 'b'.

Input: s = "bb"
Output: "b#"
Explanation:
At i=0 ("b"): First non-repeating character is 'b'.
At i=1 ("bb"): No non-repeating character, so '#'.
* */

public class StreamFirstNonRepeating {

    public String firstNonRepeating(String s) {

        // incorrect approach
        /*
        String result = "";

        char[] arr = s.toCharArray();
        int n = arr.length;

        result += arr[0];

        for(int i=1; i<n; i++){
            if(arr[i] == arr[i-1]){
                result += '#';
            }else{
                if(result.endsWith("#")){
                    result += arr[i];
                }else{
                    result += arr[i-1];
                }
            }
        }
        return result;
        */

        int n=s.length();
        if(n==0)
            return "";

        HashMap<Character,Integer> set = new HashMap<>();
        Queue<Character> q= new LinkedList<>();
        StringBuilder ans = new StringBuilder();

        for(int i=0;i<n;i++)
        {
            char ch=s.charAt(i);
            set.put(ch,set.getOrDefault(ch,0)+1);
            q.add(ch);

            while(!q.isEmpty()&&set.get(q.peek())>1)
            {
                q.poll();
            }
            if(q.isEmpty())
            {
                ans.append('#');
            }
            else{
                ans.append(q.peek());
            }
        }
        return ans.toString();
    }
}
