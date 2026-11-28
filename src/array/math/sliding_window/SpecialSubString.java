package array.math.sliding_window;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/*
Special Substring

String s of length N contains only lowercase letters.
find the length of the longest substring of the string which satisfies the following condition:
each character c should appear <= f(c) times.

f(c) = index of c in the alphabet series.
eg. f('a') = 1, f('b') = 2, f('c') = 3, ... , f('y') = 25, f('z') = 26

Note: A substring of a string is a contiguous subsequence of that string.

input:
2
6
jyjerm
4
abbb

output:
6
3

explanation:

test case 1:
Every character appears less than its index in the English alphabet so we can consider the entire string.

test case 2:
We can consider 'b' at most 2 times, therefore, the answer is 3.
* */
public class SpecialSubString {

    //sliding window
    public static int findMaxSubstring(String s) {
        int n = s.length();
        int left = 0, right = 0;
        Map<Character, Integer> mp = new HashMap<>();
        int maxSize = Integer.MIN_VALUE;

        while (right < n) {
            char ch = s.charAt(right);
            mp.put(ch, mp.getOrDefault(ch, 0) + 1);

            while (mp.get(ch) > (ch - 'a' + 1)) {
                char leftChar = s.charAt(left);
                mp.put(leftChar, mp.get(leftChar) - 1);
                left++;
            }

            maxSize = Math.max(maxSize, right - left + 1);
            right++;
        }

        return maxSize;
    }

    // incorrect approach
    /*
    public int findMaxSubstring(String s) {

        int[] letterFrequency = new int[26];

        char[] sarr = s.toCharArray();

        int count = 0;

        int n = sarr.length;

        for(int i=0; i<n; i++){
            letterFrequency[sarr[i] - 'a']++;
            count++;
        }

        int m = letterFrequency.length; // 26

        for(int j=0; j<m; j++){
            if(letterFrequency[j] > (j+1)){
                count -= (letterFrequency[j] - (j+1));
            }
        }

        return count;
    }*/

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();

        while(--t >= 0){
            int n = scanner.nextInt();
            String s = scanner.next();
            int length = findMaxSubstring(s);
            System.out.println(length);
        }
    }
}
