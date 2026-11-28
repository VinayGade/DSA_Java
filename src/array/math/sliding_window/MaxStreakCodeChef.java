package array.math.sliding_window;

// CodeChef Streak   :  codechef/practice/arrays

/*
CodeChef offers a feature called streak count.
A streak is maintained if you solve at least one problem daily.

Om and Addy actively maintain their streaks on CodeChef.
Over a span of N consecutive days,
you have observed the count of problems solved by each of them.

Your task is to determine the maximum streak achieved by Om and Addy and
find who had the longer maximum streak.

input:
3
6
1 7 3 0 2 13
0 2 3 4 5 0
3
1 3 4
3 1 2
5
1 2 3 0 1
1 2 0 2 3

output:
Addy
Draw
Om
* */

import java.util.Scanner;

public class MaxStreakCodeChef {


    static String findMaxStreak(int[] a, int[] b, int n){

        int maxStreakOm = 0;
        int maxStreakAddy = 0;

        int streak1=0;  // Om
        int streak2=0;  // Addy

        for(int i=0; i < n; i++){
            if(a[i] > 0)
                streak1++;
            else  streak1 = 0;

            if(b[i] > 0)
                streak2++;
            else  streak2 = 0;

            maxStreakOm = Math.max(maxStreakOm, streak1);
            maxStreakAddy = Math.max(maxStreakAddy, streak2);
        }

        if(maxStreakOm == maxStreakAddy)
            return "Draw";
        else if(maxStreakOm > maxStreakAddy)
            return "Om";
        else return "Addy";
    }

    // Approach 2: clean code
    public static int calculateStreak(int[] arr, int n) {
        int streak = 0, maxStreak = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] > 0) {
                streak++;
                maxStreak = Math.max(maxStreak, streak);
            } else {
                streak = 0;
            }
        }
        return maxStreak;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] a = new int[n];  // Om
            int[] b = new int[n];  // Addy

            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }

            for (int i = 0; i < n; i++) {
                b[i] = scanner.nextInt();
            }

            String winner = findMaxStreak(a, b, n);
            System.out.println(winner);
        }
    }

    // alternate approach
    /*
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
            int omStreak = calculateStreak(a, n);
            int addyStreak = calculateStreak(b, n);

            if (omStreak > addyStreak) {
                System.out.println("OM");
            } else if (omStreak < addyStreak) {
                System.out.println("ADDY");
            } else {
                System.out.println("DRAW");
            }
        }

        scanner.close();
    }
     */
}
