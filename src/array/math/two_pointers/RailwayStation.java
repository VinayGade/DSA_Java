package array.math.two_pointers;

import java.util.Arrays;
import java.util.Scanner;

/*
Railway Station / Minimum Platforms:

Given schedule of trains and their stoppage time at a Railway Station,
find minimum number of platforms needed.

Note: If train A's departure time = 'X' and train B's arrival time = 'Y'
       then we cannot accommodate both train A and train B on same platform.

input:
3
10 2
5 10
13 5

output:
2

input:
2
2 4
6 2

output:
2

Minimum Platforms:
You are given the arrival times arr[] and departure times dep[] of all trains that arrive at a railway station on the same day.
Your task is to determine the minimum number of platforms required at the station to ensure that no train is kept waiting.
At any given time, the same platform cannot be used for both the arrival of one train and the departure of another.
Therefore, when two trains arrive at the same time, or when one arrives before another departs,
additional platforms are required to accommodate both trains.

Input: arr[] = [900, 940, 950, 1100, 1500, 1800], dep[] = [910, 1200, 1120, 1130, 1900, 2000]
Output: 3
Explanation: There are three trains during the time 9:40 to 12:00. So we need a minimum of 3 platforms.
* */

public class RailwayStation {

    public static void main(String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);

        int N = scanner.nextInt();
        int[] arr = new int[N];
        int[] dep = new int[N];

        for (int i = 0; i < N; i++){
            arr[i] = scanner.nextInt();
            int stoppage = scanner.nextInt();
            dep[i] = arr[i] + stoppage;
        }

        int count = countPlatforms(arr, dep, N);

        System.out.println(count);
    }

    static int countPlatforms(int[] arr, int[] dep, int n){

        Arrays.sort(arr);
        Arrays.sort(dep);

        int count = 1;
        int currPlatforms = 1;

        int i=1;
        int j=0;

        //iterate over arrival and departure Arrays

        while(i<n && j<n){

            // if next train arrives before thee last train departs
            if(arr[i] <= dep[j]){
                currPlatforms++;
                count = Math.max(count, currPlatforms);
                i++;
            }else{
                currPlatforms--;
                j++;
            }
        }

        return count;
    }

    // Function to find the minimum
    // number of platforms required
    static int minPlatform(int[] arr, int[] dep) {
        int n = arr.length;
        int res = 0;

        // Sort the arrays
        Arrays.sort(arr);
        Arrays.sort(dep);

        // Pointer to track the departure times
        int j = 0;

        // Tracks the number of platforms needed at any given time
        int cnt = 0;

        // Check for each train
        for (int i = 0; i < n; i++) {

            // Decrement count if other
            // trains have left
            while (j < n && dep[j] < arr[i]) {
                cnt--;
                j++;
            }

            // one platform for current train
            cnt++;

            res = Math.max(res, cnt);
        }

        return res;
    }
}
