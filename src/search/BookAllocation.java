package search;

// Book Allocation
/*
You are given an array represents the number of pages in books and
total m students
You need to allocate all books to the students such that
 - Each student gets at least one book
 - Each book should be allocated to exactly one student
 - Books must be allocated in a contiguous manner (consecutive books)

 Find the minimum possible value of the maximum number of pages allocated to any student
 If it's impossible to allocate books according to the given conditions, return -1.

 input:
 2
4 2
12 34 67 90
4 3
12 34 67 90

output:
113
90

Explanation:
Test Case 1:

Possible Allocations:

{12, 34} | {67, 90} ? Maximum pages = 157
{12, 34, 67} | {90} ? Maximum pages = 113 (Optimal)
Test Case 2:

Possible Allocations:

{12} | {34} | {67, 90} ? Maximum pages = 157
{12, 34} | {67} | {90} ? Maximum pages = 90 (Optimal)
{12} | {34, 67} | {90} ? Maximum pages = 101

input:
2
5 3
1 2 3 4 5
3 5
1 2 3

output:
6
-1
* */

import java.util.Arrays;
import java.util.Scanner;

public class BookAllocation {

    static int bookAllocation(int[] arr, int k) {
        int low = Arrays.stream(arr).max().orElse(0);
        int high = Arrays.stream(arr).sum();
        while (low <= high) {
            int mid = (low + high) / 2;
            if (studentsAllocated(arr, mid) <= k) {
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }
        return low;
    }

    static int studentsAllocated(int[] arr, int maxPages) {
        int currentPages = 0;
        int students = 1;
        for (int i = 0; i < arr.length; i++) {
            if (currentPages + arr[i] <= maxPages) {
                currentPages += arr[i];
            }
            else {
                currentPages = arr[i];
                students++;
            }
        }
        return students;
    }

    // approach 2: binary search
    static int findPages(int[] arr, int k){
        int n = arr.length;

        // Case 1: Not enough books
        if (k > n)
            return -1;

        int min = findLargest(arr, n);
        int max = findSum(arr);
        int result = -1;
        while(min <= max){
            int mid = (min + max) / 2;
            if(isFeasible(arr, n, k, mid)){
                result = mid;
                max = mid-1;
            }else{
                min = mid+1;
            }
        }
        return result;
    }

    private static boolean isFeasible(int[] arr, int n, int k, int limit) {
        int students = 1;
        int sum = 0;

        for(int i=0; i<n; i++) {
            if (arr[i] > limit){
                return false;
            }
            if((sum + arr[i]) > limit){
                students++;
                sum = arr[i];
            }else{
                sum += arr[i];
            }
        }
        return students<=k;
    }

    private static int findLargest(int [] arr, int n){
        int largest = arr[0];
        for(int i=1; i<n; i++){
            largest = Math.max(arr[i], largest);
        }
        return largest;
    }

    private static int findSum(int[] arr){
        int sum = 0;
        for(int x: arr){
            sum += x;
        }
        return sum;
    }

    public static void main(String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t--> 0) {
            int n = sc.nextInt(); // number of books
            int m = sc.nextInt(); // number of students

            int[] books = new int[n];
            for (int i = 0; i < n; i++) {
                books[i] = sc.nextInt();
            }

            // If students > books, allocation impossible
            if (m > n) {
                System.out.println(-1);
                continue;
            }
            System.out.println(bookAllocation(books, m));
        }
    }
}
