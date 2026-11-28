package sort.problems;

import java.util.Arrays;
import java.util.Scanner;

/*
Racing Horses   // codechef.com/practice/course/sorting/SORTING/problems/HORSES

Chef is very fond of horses. He enjoys watching them race.
As expected, he has a stable full of horses.
He, along with his friends, goes to his stable during the weekends to watch
a few of these horses race.
Chef wants his friends to enjoy the race and so he wants the race to be close.
This can happen only if the horses are comparable on their skill
 i.e. the difference in their skills is less.

There are N horses in the stable. The skill of the horse i is represented by an integer S[i].
The Chef needs to pick 2 horses for the race such that the difference in their skills is minimum.
This way, he would be able to host a very interesting race.
 Your task is to help him do this and report the minimum difference that is possible between 2 horses in the race.

 Constraints:
1 ≤ T ≤ 10
2 ≤ N ≤ 5000
1 ≤ S[i] ≤ 1000000000

input:
1
5
4 9 1 32 13

Output:
3
* */

public class RacingHorses {

    static long racingHorses(long[] s, int n){

        Arrays.sort(s);

        long[] diff = new long[n-1];
        long minDifference = Long.MAX_VALUE;

        int j = 0;
        for(int i=1; i<n; i++){

            long d = s[i] - s[i-1];
            diff[j] = d;

            minDifference = Math.min(minDifference, d);
        }

        return minDifference;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        while (t-- > 0) {
            int n = scanner.nextInt();
            long[] s = new long[n];
            for (int i = 0; i < n; i++) {
                s[i] = scanner.nextLong();
            }

            long minDifference = racingHorses(s, n);
            System.out.println(minDifference);
        }
    }
}
