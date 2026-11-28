package hashing;

import java.util.HashMap;

/*
Input: arr[] = [1, 0, 1, 1, 0]
Output: [0, 0, 1, 1, 1]

Input: arr[] = [1, 0, 1, 1, 1, 1, 1, 0, 0, 0]
Output: [0, 0, 0, 0, 1, 1, 1, 1, 1, 1]

Input: arr[] = [1, 1, 1, 1]
Output: [1, 1, 1, 1]
*/

public class BinaryArraySorting {

    static void binSort(int[] arr) {

        HashMap<Integer, Integer> frequencyMap = findFrequency(arr);

        if(frequencyMap.containsKey(0) && frequencyMap.containsKey(1) ){

            int i = 0;
            int j = frequencyMap.get(0);

            while(i < j){
                arr[i] = 0;
                i++;
            }
            while(j < arr.length){
                arr[j] = 1;
                j++;
            }
        }
    }

    static HashMap<Integer, Integer> findFrequency(int[] arr){

        HashMap<Integer, Integer> frequencyMap = new HashMap<>();

        for(int x: arr){
            frequencyMap.put(x, frequencyMap.getOrDefault(x, 0) + 1);
        }
        return frequencyMap;
    }

    // 2 - pointers
    static void binarySort(int[] arr) {

        // 2 - pointers

        int left = 0;
        int right = arr.length-1;

        while(left < right){

            if(arr[left] == 1 && arr[right] == 0){

                //swap
                int t = arr[left];
                arr[left] = arr[right];
                arr[right] = t;

                left++;
                right--;

            }else if(arr[left] == 0){
                left++;
            }else{
                right--;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 0, 1, 1, 1, 1, 1, 0, 0, 0};

        binSort(arr);

        for(int x: arr){
            System.out.print(x+" ");
        }
    }
}
