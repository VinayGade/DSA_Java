package search.practice;

/*
 Index of first occurrence

Find the index of the first occurrence of element in sorted array.

arr[] = [5, 10, 10, 15, 15]
x = 15

output: 3
* */

public class IndexFirstOccurrence {

    static int findFirstOccurrence(int[] arr, int key){

        int left = 0;
        int right = arr.length - 1;

        while(left < right){

            int mid = (left + right) / 2;

            if(arr[mid] < key){
                left = mid + 1;
            }else if(arr[mid] > key){
                right = mid - 1;
            }else{
                if(mid == 0 || arr[mid] != arr[mid - 1]){
                    return mid;
                }else{
                    right = mid - 1;
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {

        int[] arr = {5, 10, 10, 15, 15};
        int x = 15;

        int firstOccurrence = findFirstOccurrence(arr, x);

        System.out.println(firstOccurrence);
    }
}
