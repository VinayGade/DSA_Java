package bitwise;

import java.util.Scanner;

// Least significant bit, and most significant bit
/*
The least significant bit (LSB) is the rightmost bit in a binary representation of a number.
 In binary, each digit or bit represents a power of 2.
The least significant bit represents the smallest power of 2 in the binary number

input:
6

output:
3

input:
7

output:
2

Initial Binary Representation: The binary representation of 6 is 110.

Flipping the LSB: The LSB is the rightmost bit (0 in this case).
Flipping it means changing 0 to 1 or 1 to 0. So, 110 becomes 111.

Flipping the MSB: The MSB is the leftmost bit (1 in this case).
Flipping it means changing 1 to 0 or 0 to 1. So, 111 becomes 011

Decimal Conversion: The new binary representation 011 is equivalent to 3 in decimal.
* */

public class LsbMsb {

    public static void main(String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);

        int N = scanner.nextInt();

        String str = Integer.toBinaryString(N);

        StringBuilder binary = new StringBuilder(str);

        int length = binary.length();

        char msb = binary.charAt(0);
        //change MSB

        if(msb == '0')
            binary.setCharAt(0, '1');
        else
            binary.setCharAt(0, '0');

        char lsb = binary.charAt(length - 1);

        if(lsb == '0')
            binary.setCharAt((length - 1), '1');
        else
            binary.setCharAt((length - 1), '0');

        int converted = Integer.parseInt(binary.toString(), 2);

        System.out.println(converted);
    }

    // approach 2:
    /*
    public static void main(String[] args) {
        // your code goes here
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // flipping the least significant bit
        n = n ^ 1;
        // finding the position of the most significant bit
        int pos = 0;
        int n1 = n;
        while (n1 != 0) {
            n1 /= 2;
            pos++;
        }
        pos--;
        // flipping the most significant bit
        n = n ^ (1 << pos);
        System.out.println(n);

        sc.close();
    }
    */
}
