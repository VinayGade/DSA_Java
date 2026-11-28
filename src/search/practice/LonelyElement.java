package search.practice;

//CodeChef/practice/binary-search/ Lonely Element

/*
Lonely Element:

You are given a sorted array A. |A| = N

every element occurs exactly twice, except for one element which occurs only once - Lonely Element

Find and print the element that occurs only once.

Your solution should run in O(log N) time and use O(1) extra memory.

Input
11
1 1 3 3 4 4 6 6 8 9 9

Output
8

Input:
5
2 2 5 7 7

Output
5
* */
public class LonelyElement {

    public static int lonely(int[] arr) {

        int n = arr.length;

        if(n==1){
            return arr[0];
        }

        int i=0;
        int j=1;

        while (i < n - 1) { //Ensure j doesn't go out of bound
            if (arr[i] == arr[j]) {
                i += 2;
                j += 2;
            } else {
                return arr[i];
            }
            if(j >= n){
                //Handles the case where the unique element is the last one
                return arr[i];
            }
        }
        return arr[i];
    }

    public static int findLonely(int[] arr) {

        int left = 0;
        int right = arr.length - 1;

        while(left < right){
            int mid = left + ( right - left ) / 2;

            // pairs of same numbers... except lonely number

            // pairs "start" at even indices

            // ensure mid is even
            if(mid % 2 == 1)
                mid--;

            if(arr[mid] == arr[mid+1]){// all pairs till mid are valid...
                left = mid+2;
            }else{
                right = mid;
            }
        }
        return arr[left];
    }

    public static void main(String[] args) {

        int[] arr = {2, 2, 5, 7, 7};
        int n = 5;

        int lonely = findLonely(arr);

        System.out.print(lonely);
    }
}
