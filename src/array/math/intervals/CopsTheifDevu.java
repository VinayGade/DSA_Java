package array.math.intervals;

import java.util.*;

/*
Codechef : Cops and the Thief Devu

There are 100 houses located on a straight line.
The first house is numbered 1 and the last one is numbered 100.
Some M houses out of these 100 are occupied by cops.

Thief Devu has just stolen PeePee's bag and is looking for a house to hide in.

PeePee uses fast 4G Internet and sends the message to all the cops that a thief named Devu
has just stolen her bag and ran into some house.

Devu knows that the cops run at a maximum speed of x houses per minute in a straight line and
they will search for a maximum of y minutes.
Devu wants to know how many houses are safe for him to escape from the cops.
Help him in getting this information.

Input
First line contains T, the number of test cases to follow.

First line of each test case contains 3 space separated integers: M, x and y.

For each test case, the second line contains M space separated integers
which represent the house numbers where the cops are residing.

Output
For each test case, output a single line containing the number of houses
which are safe to hide from cops.

input:
   3
4 7 8
12 52 56 8
2 10 2
21 75
2 5 8
10 51

output:
0
18
9
* */
public class CopsTheifDevu {

    private static final int TOTAL_HOUSES = 100;

    // Approach 1: Interval Merging  O (M log M)

    static class Interval implements Comparable<Interval> {
        int start, end;

        Interval(int start, int end) {
            this.start = start;
            this.end = end;
        }

        @Override
        public int compareTo(Interval other) {
            return Integer.compare(this.start, other.start);
        }
    }

    private static int countSafeHousesIntervals(Interval[] intervals) {
        Arrays.sort(intervals);

        List<Interval> merged = new ArrayList<>();
        for (Interval current : intervals) {
            if (merged.isEmpty() || merged.get(merged.size() - 1).end < current.start) {
                merged.add(new Interval(current.start, current.end));
            } else {
                Interval last = merged.get(merged.size() - 1);
                last.end = Math.max(last.end, current.end);
            }
        }

        int unsafeCount = 0;
        for (Interval interval : merged) {
            unsafeCount += (interval.end - interval.start + 1);
        }

        return TOTAL_HOUSES - unsafeCount;
    }

    // Approach 2: Boolean Array

    private static int countSafeHouses(int[] copHouses, int maxReach) {
        boolean[] isSafe = new boolean[TOTAL_HOUSES + 1];
        // Initialize houses 1 to 100 as safe
        for (int i = 1; i <= TOTAL_HOUSES; i++) {
            isSafe[i] = true;
        }

        for (int cop : copHouses) {
            int minHouse = Math.max(1, cop - maxReach);
            int maxHouse = Math.min(TOTAL_HOUSES, cop + maxReach);

            for (int j = minHouse; j <= maxHouse; j++) {
                isSafe[j] = false;
            }
        }

        int safeCount = 0;
        for (int i = 1; i <= TOTAL_HOUSES; i++) {
            if (isSafe[i]) {
                safeCount++;
            }
        }
        return safeCount;
    }

    // Approach 3: Set-based
    // HashSet to accumulate distinct unsafe house indices.
    /*
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int testCases = sc.nextInt();

        while (testCases-- > 0) {
            int numCops = sc.nextInt();
            int speed = sc.nextInt();
            int minutes = sc.nextInt();

            int maxReach = speed * minutes;
            Set<Integer> unsafeHouses = new HashSet<>();

            for (int i = 0; i < numCops; i++) {
                int cop = sc.nextInt();
                int start = Math.max(1, cop - maxReach);
                int end = Math.min(TOTAL_HOUSES, cop + maxReach);

                for (int h = start; h <= end; h++) {
                    unsafeHouses.add(h);
                }
            }

            System.out.println(TOTAL_HOUSES - unsafeHouses.size());
        }
        sc.close();
    }
     */


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int testCases = sc.nextInt();

        while (testCases-- > 0) {
            int numCops = sc.nextInt();
            int speed = sc.nextInt();
            int minutes = sc.nextInt();

            Interval[] intervals = new Interval[numCops];
            int maxReach = speed * minutes;

            for (int i = 0; i < numCops; i++) {
                int cop = sc.nextInt();
                int start = Math.max(1, cop - maxReach);
                int end = Math.min(TOTAL_HOUSES, cop + maxReach);
                intervals[i] = new Interval(start, end);
            }

            int safeHousesCount = countSafeHousesIntervals(intervals);

            System.out.println(safeHousesCount);
        }
        sc.close();
    }
}
