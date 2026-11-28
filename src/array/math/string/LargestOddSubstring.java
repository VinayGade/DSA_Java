package array.math.string;

/*
LeetCode 1903. Largest Odd Number in String

Codechef: String: Largest Odd Substring

You are given a string S consisting of digits representing a large integer.
find the largest-valued odd integer (as a substring of S) that can be obtained.

If no odd integer exists in S, print -1.

input:
128764

output:
1287

input:
60042

output:
-1

input:
987654321

output:
987654321

Input: num = "52"
Output: "5"

Input: num = "4206"
Output: ""

Input: num = "35427"
Output: "35427"
* */
public class LargestOddSubstring {

    public static String findLargestOddSubstring(String num) {

        char[] arr = num.toCharArray();
        int n = arr.length;

        //int left = 0;
        int right = n-1;

        StringBuilder result = new StringBuilder();

        if(isOdd(arr[right]))
            return num;

        while(right > 0){
            if(isOdd(arr[right])){
                result.append(num, 0, right+1);
                break;
            }
            right--;
        }

        if(right == 0){
            return isOdd(arr[right]) ? String.valueOf(arr[right]) : "-1";
        }else{
            return result.toString();
        }
    }

    static boolean isOdd(char c){
        return (int) c % 2 == 1;
    }

    public static void main(String[] args) {
        String num ="987654321";
        String largestOdd = findLargestOddSubstring(num);

        System.out.print(largestOdd);
    }

    // without using StringBuilder
    public static String findLargestOddSubString(String num) {

        // Start from the end and find the last odd digit
        int i = num.length() - 1;
        while (i >= 0) {
            char ch = num.charAt(i);

            if ((int) ch % 2 == 1) { // Check if digit is odd
                break;
            }
            i--;
        }

        if (i == -1) {
            // No odd digit found
            return "-1";
        } else {
            // Return substring from start to the last odd digit
            return num.substring(0, i + 1);
        }
    }
}
