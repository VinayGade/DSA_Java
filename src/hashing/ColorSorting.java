package hashing;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/*
https://www.codechef.com/practice/course/dsa-challenges/DSAMONDAY12P/problems/SORTARRAYS

LeetCode 75. Sort Colors

Color Sorting Challenge

Chef has an array of N balls where each ball is painted red, white, or blue.
The balls are represented by integers:
0 -> Red
1 -> white
2 -> blue
Chef wants to arrange the balls so that balls of the same color are together in the order:
Red, White, then Blue.

Help Chef sort the array in-place, without using any built-in sorting functions.

input:
7
0 2 1 2 0 1 0

output:
0 0 0 1 1 2 2

input:
5
1 1 2 0 2

output:
0 1 1 2 2
* */

public class ColorSorting {

    // Approach 1: HashMap

    public static void sortColors(int[] balls) {

        Map<Integer, Integer> colorFrequency = findColorCount(balls);

        int n = balls.length;
        int red = 0;   // code = 0
        int white = 0;  // code = 1
        int blue = 0;   // code = 2

        int i = 0; // rearrange colors

        for(Map.Entry<Integer, Integer> entry: colorFrequency.entrySet()){

            int color = entry.getKey();
            int frequency = entry.getValue();

            if(frequency == 1){
                balls[i] = color;

            }else{
                int j = 0;
                while(j < frequency){
                    int k = i+j;
                    balls[k] = color;
                    j++;
                }
            }
            i += frequency;
            if(i >= n){
                break;
            }
        }
    }

    public static Map<Integer, Integer> findColorCount(int[] balls){

        Map<Integer, Integer> colorFrequency = new HashMap<>();

        for(int color: balls){
            if(colorFrequency.containsKey(color)){
                int frequency = colorFrequency.get(color);
                colorFrequency.put(color, frequency + 1);
            }else{
                colorFrequency.put(color, 1);
            }
        }

        return colorFrequency;
    }

    // Approach 2: 3 - pointers : count0, count1, count2
    public static void sortColorsBalls(int[] nums) {
        int n = nums.length;

        // Count occurrences
        int count0 = 0, count1 = 0, count2 = 0;
        for (int num : nums) {
            if (num == 0)
                count0++;
            else if (num == 1)
                count1++;
            else
                count2++;
        }

        // Fill prefix with 0s and 1s
        for (int i = 0; i < count0; i++)
            nums[i] = 0;

        for (int i = count0; i < (count0 + count1); i++)
            nums[i] = 1;

        // Fill suffix with 2s
        for (int i = (count0 + count1); i < n; i++)
            nums[i] = 2;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        int[] balls = new int[n];

        for(int i=0; i<n; i++){
            balls[i] = scanner.nextInt();
        }

        System.out.println("\nbefore sort :\n");
        for(int j=0; j<n; j++){
            System.out.print(balls[j]+" ");
        }

        sortColors(balls);

        System.out.println("\nafter sort :\n");

        for(int i=0; i<n; i++){
            System.out.print(balls[i]+" ");
        }

    }
}
