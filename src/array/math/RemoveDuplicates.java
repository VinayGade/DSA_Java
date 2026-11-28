package array.math;

// Length of array after removing duplicate elements

import java.util.ArrayList;
import java.util.List;

public class RemoveDuplicates {
    public static void main(String[] args) {
        //int[] arr = {1, 2, 3, 3, 4, 5, 5, 6 ,7, 8, 9, 9};
        int[] arr = {0,0,1,1,1,2,2,3,3,4};
        /*
        int[] expectedArr= new Solution().removeDuplicates(arr);

        System.out.println("\nafter removing duplicates");
        for(int x: expectedArr)
            System.out.print(" "+x);

        //System.out.println(" k ="+expectedArr.length);

         */

        int count = countUnique(arr);

        System.out.println(count);

    }

    // most optimised approach : count number of unique elements
    static int countUnique(int[] a){
        int n = a.length;
        int count = 0;
        for(int i=0; i < n-1; i++){
            if(a[i] == a[i+1]){
                count++;
            }
        }
        return n-count;
    }

    // 2 - pointers
    static int removeDuplicates(int[] arr) {

        int n = arr.length;

        List<Integer> distincts = new ArrayList<>();
        distincts.add(arr[0]);

        int i = 0;
        int j = 1;

        while(i < n && j < n){

            if(arr[i] != arr[j]){
                distincts.add((arr[j]));
                i = j;
            }else{
                i++;
            }
            j++;
        }

        int m = distincts.size();

        //int[] result = new int[m];

        int k = 0;
        for(int x: distincts){
            arr[k] = x;
            k++;
        }
        return m;
    }
}

class Solution {
    public int[] removeDuplicatesOld(int[] nums) {
        int k = nums.length;
        int n = nums.length;

        /*

        arraycopy(Object src, int srcPos, Object dest, int destPos, int length)
Copies an array from the specified source array, beginning at the specified position, to the specified position of the destination array.

         */
        
        for(int i=1; i<n; i++){

            if(nums[i] == nums[i-1]){
                System.arraycopy(nums, i, nums, (i-1), (n-i));
                k--;
            }
        }
        k=k+1; // since nums[0] isn't considered in loop
        System.out.println(" \nk ="+k);
        System.out.println("\nPrint after removing duplicates");
        for(int x: nums)
            System.out.print(" "+x);
        return nums;
    }

    public int[] removeDuplicates(int[] nums){

        int n = nums.length;
        int k = 1;
        int i = 0;

        while( i < (n-1)){
            if(nums[i] != nums[i+1]){
                nums[k] = nums[i+1];
                k++;
            }
            i++;
        }

        System.out.println("\nk ="+k);
        return nums;
    }

    public static int removeDuplicateElements(int[] arr) {

        int n = arr.length;

        if(n == 0)
            return 0;

        int j = 0;
        for(int i = 1; i < n; i++){

            if(arr[i] != arr[j]){
                j++;
                arr[j] = arr[i];
            }
        }

        return j+1;
    }
}
