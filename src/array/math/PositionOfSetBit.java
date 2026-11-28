package array.math;

// Position of the Set Bit

/*
Given an integer n, determine position of the only set bit (1) in its binary representation.
The position is counted starting from 1 at the least significant bit (LSB).

If n contains exactly one set bit, return its position.
If n contains no set bits or more than one set bit, return -1.

Input: n = 2
Output: 2
Explanation: 2 is represented as "10" in binary.
It has only one set bit, which is at position 2.

Input: n = 5
Output: -1
Explanation: 5 is represented as "101" in binary.
It has two set bits; therefore, the output is -1.
* */

public class PositionOfSetBit {

    public static int findPosition(int n) {
        int pos = -1;
        String binary = convertToBinary(n);
        int length = binary.length();
        for(int i = 0; i < length; i++){
            if(binary.charAt(i) == '1'){
                if(pos == -1){
                    pos = i+1;
                }else{
                    pos = -1;
                    break;
                }
            }
        }
        return pos;
    }

    public static String convertToBinary(int number){
        String binary = "";
        while(number > 0){
            int lsb = number % 2;
            binary += lsb;
            number /= 2;
        }
        return binary;
    }

    public static int findSetBitPosition(int number){
        int position = -1;
        //StringBuilder binary = new StringBuilder();
        boolean found = false;
        int index = 1;
        while(number > 0){
            int lsb = number % 2;
            //binary.append(lsb);
            if(lsb == 1) {
                if (found)
                    return -1;
                else {
                    found = true;
                    position = index;
                }
            }
            index++;
            number /= 2;
        }
        return position;
    }

    /*
    def findPosition(n: int) -> int:
    # code here
    result = -1
    binary = ""
    found = False
    position = 1
    while n > 0:
        lsb = n % 2
        binary += str(lsb)
        if lsb == 1:
            if found:
                return -1
            else:
                found = True
                result = position
        position += 1
        n //= 2
    return result
    * */

    public static void main(String[] args) {

        int number = 5;
        int position = findPosition(number);
        System.out.println(position);

        number = 12;
        position = findPosition(number);
        System.out.println(position);

        number = 256;
        position = findSetBitPosition(number);
        System.out.println(position);

        number = 32;
        position = findPosition(number);
        System.out.println(position);

        number = 16;
        position = findSetBitPosition(number);
        System.out.println(position);
    }
}
