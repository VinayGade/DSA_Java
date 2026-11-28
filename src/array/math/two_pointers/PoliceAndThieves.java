package array.math.two_pointers;

// Police and Thieves

/*
Given an array arr[], where each element contains either a 'P' for policeman or
'T' for thief.
Find the maximum number of thieves that can be caught by the police.

Each policeman can catch only one thief.
A policeman cannot catch a thief who is more than k units away from him.

Input: arr[] = ['P', 'T', 'T', 'P', 'T'], k = 1
Output: 2
Explanation: Maximum 2 thieves can be caught. First policeman catches first thief and
second police man can catch either second or third thief.

Input: arr[] = ['T', 'T', 'P', 'P', 'T', 'P'], k = 2
Output: 3
Explanation: Maximum 3 thieves can be caught.
* */
public class PoliceAndThieves {

    public static int catchThieves(int[] arr, int k) {

        int n = arr.length;

        int count = 0;

        int pPos = 0;
        int tPos = 0;

        while(pPos < n && tPos < n){
            if(arr[pPos] != 'P' || (tPos - pPos) > k){
                pPos++;
                continue;
            }
            if(arr[tPos] != 'T' || (pPos - tPos) > k){
                tPos++;
                continue;
            }
            pPos++;
            tPos++;
            count++;
        }
        return count;
    }

    public static void main(String[] args) {

        int[] arr = {'T', 'T', 'P', 'P', 'T', 'P'};
        int k = 2;

        int count = catchThieves(arr, k);

        System.out.print(count);
    }
}
