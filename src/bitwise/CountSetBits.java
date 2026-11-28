package bitwise;

// LeetCode 191. Number of 1 Bits

/*
Given a positive integer n, write a function that returns the number of set bits
in its binary representation

Example 1:

Input: n = 11

Output: 3

Explanation:

The input binary string 1011 has a total of three set bits.

Example 2:

Input: n = 128

Output: 1

Explanation:

The input binary string 10000000 has a total of one set bit.

Example 3:

Input: n = 2147483645

Output: 30

Explanation:

The input binary string 1111111111111111111111111111101 has a total of thirty set bits.
* */

import java.util.Scanner;

public class CountSetBits {

    // Approach 1: Convert decimal to binary

    static int hammingWeight(int n) {

        String binary = convertToBinary(n);
        int size = binary.length();
        int count = 0;
        int i = 0;
        while(i < size){
            if(binary.charAt(i) == '1'){
                count++;
            }
            i++;
        }
        return count;
    }

    static String convertToBinary(int decimal){
        String binary = "";
        while (decimal > 0) {
            binary = (decimal % 2) + binary;
            decimal = decimal / 2;
        }
        return binary;
    }

    // Approach 2: Bitwise 

    public static int countSetBits(int number){

        int count = 0;

        while(number > 0){
            count += (number & 1);
            number >>= 1;
        }

        return count;
    }

    /**
     * Recursive solution based on Most Significant Bit (MSB).
     *
     * Time Complexity: O(log N)
     * Space Complexity: O(log N) due to call stack
     */
    private int getMaxPowerOf2(int n) {
        int m = 0;
        while ((1 << (m + 1)) <= n) {
            m++;
        }
        return m;
    }

    public int countSetBits_Recursive(int n) {
        if (n <= 0) return 0;

        int m = getMaxPowerOf2(n); // Largest m such that 2^m <= n

        int bitsUpTo2m = m * (1 << (m - 1));         // Set bits in [0, 2^m - 1]
        int msbBits = n - (1 << m) + 1;             // MSB set bits in [2^m, n]
        int remainingBits = countSetBits_Recursive(n - (1 << m)); // Recursion for lower bits

        return bitsUpTo2m + msbBits + remainingBits;
    }

    /**
     * DP approach shifting bits rightwards.
     *
     * Time Complexity: O(N)
     * Space Complexity: O(N)
     */
    public int countSetBits_DP(int n) {
        int[] dp = new int[n + 1];
        int totalSetBits = 0;

        for (int i = 1; i <= n; i++) {
            dp[i] = dp[i >> 1] + (i & 1);
            totalSetBits += dp[i];
        }

        return totalSetBits;
    }

    /**
     * Counts total set bits from 1 to N using column-wise period calculation.
     *
     * Time Complexity: O(log N) - Loop runs roughly 31 times for a 32-bit integer
     * Space Complexity: O(1)
     */
    public int countSetBits_Bitwise(int n) {
        n++; // Shift to 1-based size (0 to N has N + 1 numbers)
        int totalSetBits = 0;
        int i = 0; // Bit position index

        while ((1 << i) <= n) {
            int period = 1 << (i + 1); // 2^(i + 1)

            // Count full groups of set bits at position i
            int fullPeriods = n / period;
            totalSetBits += fullPeriods * (1 << i);

            // Count remaining set bits in the incomplete trailing group
            int remainder = n % period;
            totalSetBits += Math.max(0, remainder - (1 << i));

            i++;
        }

        return totalSetBits;
    }

    /**
     * Uses Java's intrinsic Integer.bitCount().
     *
     * Time Complexity: O(N)
     * Space Complexity: O(1)
     */
    public int countSetBits_BuiltIn(int n) {
        int totalSetBits = 0;
        for (int i = 1; i <= n; i++) {
            totalSetBits += Integer.bitCount(i);
        }
        return totalSetBits;
    }

    public static void main(String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);

        int N = scanner.nextInt();

        System.out.println(hammingWeight(N));
    }
}
