package search.practice;

/*
Split Array with Minimum Largest Sum

You are given an array of integers A of size N and integer K.
Your task is to split the array into exactly K non-empty contiguous subarrays
 such that the largest sum among these subarrays is minimized.

Return the minimized largest sum.

n=8  K=4
arr = [2 3 5 7 1 4 2 6]

output: 9

sub-arrays: [[1 4 4], [2 6], [3]]

input:
n=8 k=4
arr = [2 3 5 7 1 4 2 6]

output:
10

sub-arrays: [[2,3,5], [7], [1,4,2], [6]]
* */
public class SplitArrayMinimumLargestSum {

    static long splitArray(int k, int[] arr) {

        long low = (long) findLargest(arr);
        long high = computeSum(arr);

        long result = high;

        while(low <= high){

            long mid = low + (high - low) / 2;

            if(canSplit(arr, k, mid)){
                result = mid;
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return result;
    }

    static int findLargest(int[] arr){
        int largest = 0;
        for(int x: arr){
            largest = Math.max(x, largest);
        }
        return largest;
    }

    static long computeSum(int[] arr){
        long sum = 0;

        for(int x: arr){
            sum += x;
        }
        return sum;
    }

    static boolean canSplit(int[] arr, int k, long mid){
        int count = 1;
        long sum = 0;

        for(int x: arr){
            if((sum + x) > mid){
                count++;
                sum = x;
                if(count > k)
                    return false;
            }else{
                sum += x;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        int[] arr = {2, 3, 5, 7, 1, 4, 2, 6};

        int k = 4;

        long largestSum = splitArray(k, arr);

        System.out.print(largestSum);
    }
}
