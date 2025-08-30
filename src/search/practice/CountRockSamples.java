package search.practice;

import java.util.Arrays;
import java.util.Scanner;

/*
Counting Rock Samples:

codechef/practice/course/tcs-interview-questions/CODEVITA2020/problems/

Juan Marquinho is a geologist and he needs to count rock samples in order to send it
to a chemical laboratory. He has a problem: The laboratory only accepts rock samples
by a range of its size in ppm (parts per million).

Juan Marquinho receives the rock samples one by one and he classifies the rock samples
 according to the range of the laboratory. This process is very hard because
  the number of rock samples may be in millions.

  get the number of rocks in each of the ranges(Inclusive) accepted by the laboratory.

input:
  10 2
300 604 350 433 704 470 808 718 517 811
300 350
400 700

output:
2 4

The ranges are 300-350 and 400-700. There are 2 samples in the first range (300 and 350)
and 4 samples in the second range (604, 433, 470, 517).
 Hence the two lines of the output are 2 and 4

input:
 20 3
921 107 270 631 926 543 589 520 595 93 873 424 759 537 458 614 725 842 575 195
1 100
50 600
1 1000

output:
1 12 20
* */
public class CountRockSamples {

    public static void main(String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);

        int s = scanner.nextInt();

        int r = scanner.nextInt();

        int[] samples = new int[s];

        int[] min = new int[r];
        int[] max = new int[r];

        for (int i = 0; i < s; i++) {
            samples[i] = scanner.nextInt();
        }

        for (int i = 0; i < r; i++){
            min[i] = scanner.nextInt();
            max[i] = scanner.nextInt();
        }

        int[] counts = countRockSamples(samples, min, max);

        for (int i = 0; i < r; i++){
            System.out.print(counts[i] + (i==(r-1) ? "" : " "));
        }
    }

    static int[] countRockSamples(int[] samples, int[] min, int[] max){

        int n = min.length;
        int[] counts = new int[n];

        Arrays.sort(samples);

        for(int i=0; i<n; i++){
            counts[i] = binarySearch(samples, min[i], max[i]);
        }
        return counts;
    }

    static int binarySearch(int[] a, int low, int high){

        int leftIndex = findLowerBound(a, low);
        int rightIndex = findUpperBound(a, high);
        return rightIndex - leftIndex;
    }

    static int findLowerBound(int[] a, int key){

        int low = 0;
        int high = a.length;
        while(low < high){
            int mid = low + (high-low)/2;
            if(a[mid] < key){
                low = mid+1;
            }else{
                high = mid;
            }
        }
        return low;
    }

    static int findUpperBound(int[] a, int key){
        int low = 0;
        int high = a.length;
        while(low < high){
            int mid = low + (high-low)/2;
            if(a[mid] <= key){
                low = mid+1;
            }else{
                high = mid;
            }
        }
        return low;
    }
}
