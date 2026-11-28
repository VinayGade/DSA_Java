package array.math;

import java.util.Arrays;

// same as MinimizeHeightsII, only the following change:

// The modified height of the tower can be negative.

public class MinimizeHeightsI {

    public static int getMinDiff(int[] arr, int k) {

        int n = arr.length;

        if(n==1)
            return 0;

        // sort heights array to find smallest and largest heights
        Arrays.sort(arr);

        int smallest = arr[0];
        int largest = arr[n-1];

        int result = largest - smallest;

        // smallest possible height and largest possible height after
        // adjusting with k

        smallest = smallest + k;
        largest = largest - k;

        // traverse array to find different possiblities

        int minHeight = 0;
        int maxHeight = 0;

        for(int i=0; i<(n-1); i++){
            minHeight = Math.min(smallest, arr[i+1]-k);
            maxHeight = Math.max(largest, arr[i]+k);

            // negative heights are valid
            // if min height < 0 : invalid height , hence continue
            /*
            if(minHeight < 0)
                continue;
            */

            // update the result with minimum possible difference
            result = Math.min(result, (maxHeight - minHeight));
        }

        return result;

    }

    public static void main(String[] args) {

        int k = 3;
        int []arr = {3, 9, 12, 16, 20};

        int difference = getMinDiff(arr, k);

        System.out.print(difference);
    }
}
