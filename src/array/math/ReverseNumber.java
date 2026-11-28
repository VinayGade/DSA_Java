package array.math;

// LeetCode 7. Reverse Integer

/*
Given a signed 32-bit integer x, return x with its digits reversed.
If reversing x causes the value to go outside the signed 32-bit integer range
[-231, 231 - 1] then return 0.

Assume the environment does not allow you to store 64-bit integers (signed or unsigned).

Example 1:

Input: x = 123
Output: 321
Example 2:

Input: x = -123
Output: -321
Example 3:

Input: x = 120
Output: 21
* */

public class ReverseNumber {
// Java program to reverse a number
        // Function to reverse the number
        static int reverse(int n) {

            if(n < 0){
                n = n * -1;
            }

            // reversed number
            int rev = 0;
            // remainder
            int rem;

            while (n > 0) {
                rem = n % 10;
                rev = (rev * 10) + rem;
                n = n / 10;
            }

            return rev;
        }

        // Driver Function
        public static void main(String[] args)
        {
            int n = 4526;

            System.out.print("Reversed Number is "
                    + reverse(n));
        }
}
