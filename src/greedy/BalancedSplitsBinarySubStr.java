package greedy;

// Balanced Splits of a Binary String

/*
Given binary string s .
find the maximum number of substrings it can be split into
such that all substrings have equal number of 0s and 1s.

 If it is not possible to split s satisfying the conditions then return -1.

 Input: s = "0100110101"
Output: 4
Explanation:
The required substrings are 01, 0011, 01 and 01.

Input: s = "0111100010"
Output: 3

Input: s = "0010"
Output: -1
* */

public class BalancedSplitsBinarySubStr {

    public static int maxSubStr(String s) {

        char[] binary = s.toCharArray();
        int balance = 0;
        int count = 0;

        for(char c: binary){
            if(c == '0')
                balance++;
            else
                balance--;
            if(balance == 0)
                count++;
        }
        if(balance != 0)
            count = -1;
        return count;
    }

    public static void main(String[] args) {

        String s = "0111100010";
        int count = maxSubStr(s);

        System.out.print(count);
    }
}
