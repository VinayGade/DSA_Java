package array.math.two_pointers;

/*
String stack

You are given two strings pat and tar consisting of lowercase English characters.

You can construct a new string s by performing any one of the following operation for each character in pat:

Append the character pat[i] to the string s.
Delete the last character of s (if s is empty do nothing).

After performing operations on every character of pat exactly once,
Goal: Determine if it is possible to make the string s equal to string tar.

Input: pat = "geuaek", tar = "geek"
Output: true
Explanation: Append the first three characters of pat to s, resulting in s = "geu".
Delete the last character for 'a', leaving s = "ge".
Then, append the last two characters 'e' and 'k' from pat to s, resulting in s = "geek" = tar,

Input: pat = "agiffghd", tar = "gfg"
Output: true

Input: pat = "ufahs", tar = "aus"
Output: false
* */

public class StringStack {

    static boolean stringStack(String pat, String tar) {

        int n = pat.length();
        int m = tar.length();

        if(n < m)
            return false;

        // 2 - pointers
        int i = n-1;
        int j = m-1;

        while(i>=0 && j>=0){
            if(pat.charAt(i) == tar.charAt(j)){
                i--;
                j--;
            }else{
                i=i-2;
            }
        }
        if(j>=0)
            return false;
        else
            return true;
    }

    public static void main(String[] args) {

        String pat = "agiffghd";
        String tar = "gfg";

        boolean flag = stringStack(pat, tar);

        System.out.println(flag ? "yes" : "no");
    }
}
