package array.math;

import java.util.Scanner;

// Digit Sum Parities

/*

digitSum (N) = sum of digits of the number N = digitSum(1023) = 1+0+2+3 = 6
given number N find the smallest integer X such that X is strictly greater than N

digitSum (N) != digitSum (X) and parity(X) != parity(N)

i.e. digitSum (N) and digitSum (X) have different parity
i.e. one of them is odd and the other is even.

input:

3
123
19
509

output:

124
21
511
 */

public class DigitSumParities {

    public static void main(String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);

        int T = scanner.nextInt();

        for(int i = 0; i < T; i++){
            int N = scanner.nextInt();
            int next = nextGreaterParity(N);
            System.out.println(next);
        }
        scanner.close();
    }

    private static int nextGreaterParity(int N){
        int X = N + 1;
        int digitSum = findDigitSum(N);
        boolean isEven = digitSum % 2 == 0;
        for(int number = N+1; number < N+3; number++){
            digitSum = findDigitSum(number);
            if(isEven){
                isEven = digitSum % 2 == 0;
                if(!isEven){
                    X = number;
                    break;
                }
            }else{
                isEven = digitSum % 2 == 0;
                if(isEven){
                    X = number;
                    break;
                }
            }
        }
        return X;
    }

    private static int findDigitSum(int num){
        int digitSum = 0;
        while(num > 0){
            int lsd = num % 10;
            digitSum += lsd;
            num /= 10;
        }
        return digitSum;
    }
}
