package array.math;

// Running Comparison

/*
Alice and Bob recently got into running, and decided to compare how much they ran on different days.

They ran each for n days; on day A[i] ran meters and Bob ran B[i] meters.

For example, on a given day

If Alice ran 200 meters and Bob ran 500 meters, Alice would be unhappy but Bob would be happy.

If Alice ran 500 meters and Bob ran 240 meters, Alice would be happy but Bob would be unhappy.

If Alice ran 300 meters and Bob ran 500 meters, both Alice and Bob would be happy.

On how many of the n days were both Alice and Bob happy?

Input:

4
3
100 200 300
300 200 100
4
1000 1000 1000 1000
400 500 600 1200
4
800 399 1400 532
2053 2300 3400 23
5
800 850 900 950 1000
600 800 1000 1200 1400

Output:

1
3
0
5
* */

import java.util.Scanner;

public class RunningComparison {

    public static int countHappyDays(int[] a, int[] b, int n){

        /*
        a > 2b    ... b unhappy
        2a < b    ... a unhappy
        else.     ... a and b happy
        */

        int count = 0;

        for(int i = 0; i < n; i++){
            if(a[i] == b[i]){
                count++;
            }else{
                if(a[i] > 2*b[i] || 2*a[i] < b[i]) // a or b unhappy
                    continue;
                else
                    count++; // a and b both are happy
            }
        }
        return count;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] a = new int[n];
            int[] b = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }

            for (int i = 0; i < n; i++) {
                b[i] = scanner.nextInt();
            }

            int happyDays = countHappyDays(a, b, n);
            System.out.println(happyDays);
        }
    }
}
