package array.math.string;

import java.util.Scanner;

/*
Xor Palindrome

binary string S, |S| = N is called a xor palindrome
if the value of S[i] XoR S{N+1-i] is same for all 0 <= i <= N

for eg. 0, 1111, 0101 are all XoR Palindromes.
            1110, 110101 are not XoR Palindromes.

 Determine if it is possible to rearrange it to form a xor palindrome or not.

 input:
 4
2
00
4
0011
3
001
4
0001

output:
YES
YES
YES
NO

Explanation:

For a string of odd length, the answer is YES.

For a string of even length, the answer is YES when the count of 0 is equal to count of 1 OR
    if the count 0f 0 and 1 are even.
* */

public class XorPalindrome {

    static boolean isXorPalindrome(String s, int n){

        if(n%2 == 1)
            return true;

        else{

            int count0=0;
            int count1=0;

            for (int i = 0; i < n; i++) {
                char c = s.charAt(i);
                if(c == '0'){
                    count0++;
                }else{
                    count1++;
                }
            }

            if(count0 == count1 || count1 % 2 == 0){
                return true;
            }else{
                return false;
            }
        }
    }

    public static void main(String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();

        while (--t >= 0) {

            int N = scanner.nextInt();
            String s = scanner.next();

            boolean result = isXorPalindrome(s, N);

            if(result)
                System.out.println("YES");
            else System.out.println("NO");
        }
    }
}
