package array.math.two_pointers.hackerrank;

import java.util.HashSet;
import java.util.Set;

public class HighestValuePalindrome {

    /*
     * Complete the 'highestValuePalindrome' function below.
     *
     * The function is expected to return a STRING.
     * The function accepts following parameters:
     *  1. STRING s
     *  2. INTEGER n
     *  3. INTEGER k
     */

    public static String highestValuePalindrome_Optimised(String s, int n, int k) {

        char[] arr = s.toCharArray();

        Set<Integer> set = new HashSet<>();

        int count = 0;

        int left = 0;
        int right = n-1;

        while(left <= right){

            char leftVal = arr[left];
            char rightVal = arr[right];
            if(leftVal != rightVal){
                set.add(left);
                if(leftVal > rightVal){
                    arr[right] = leftVal;
                }else{
                    arr[left] = rightVal;
                }
                count++;
            }
            left++;
            right--;
        }

        left = 0;
        right = n-1;

        while(left <= right && k > count){
            if(arr[left] != '9'){
                if(set.contains(left) || (k - count) > 1 || left == right){
                    arr[left] = '9';
                    arr[right] = '9';
                }
                if(set.contains(left) || left == right){
                    count++;
                }else if((k - count) > 1){
                    count+=2;
                }
            }
            left++;
            right--;
        }

        return (count <= k ) ? new String(arr) : "-1";
    }

    public static String highestValuePalindrome(String s, int n, int k) {

        char[] arr = s.toCharArray();
        int left = 0;
        int right = n - 1;
        int changes = 0;

        while (left < right) {
            if (arr[left] != arr[right]) {
                char maxChar = (char) Math.max(arr[left], arr[right]);
                arr[left] = maxChar;
                arr[right] = maxChar;
                changes++;
            }
            left++;
            right--;
        }

        if (changes > k) {
            return "-1";
        }

        left = 0;
        right = n - 1;
        while (left <= right) {
            if (left == right) {
                if (k - changes > 0) {
                    arr[left] = '9';
                }
            } else {
                if (arr[left] < '9') {
                    if (k - changes >= 2 && arr[left] == s.charAt(left) && arr[right] == s.charAt(right)) {

                        arr[left] = '9';
                        arr[right] = '9';
                        changes += 2;
                    } else if (k - changes >= 1 && s.charAt(left) != s.charAt(right)) {

                        arr[left] = '9';
                        arr[right] = '9';
                        changes++;
                    }
                }
            }
            left++;
            right--;
        }

        return new String(arr);
    }

    public static void main(String[] args) {

        String s = "1231";
        int n = 4;
        int k = 3; // expected result s ="9339"

        String palindrome = highestValuePalindrome(s, n, k);

        System.out.print(palindrome);
    }
}
