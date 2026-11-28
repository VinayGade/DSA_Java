package search.practice;

import java.util.Scanner;

// Book Allocation

/*

You have N books, where the ith book have A[i] pages.
There are M students.
You need to distribute all books to the students with these rules:

Each student must get at least one book.
Each book can be given to only one student.
The books given to a student must be next to each other (contiguous).

Your task is to distribute the books so that the maximum pages any student gets is as small as possible.

If it is not possible to distribute the books, print -1.

input:
4 2
12 34 67 90

output:
113

input:
5 4
25 46 28 49 24

output:
71

* */
public class AllocateBooks {

    // Approach 1 : clean code

    static long allocateBooks(long[] books, int n, int m) {
        if(m > n)
            return -1;

        long low = findMax(books);
        long high = findSum(books);
        long result = binarySearch(low, high, books, n, m);
        return result;
    }

    static long binarySearch(long low, long high, long[] books, int n, int m){

        long result = -1;
        while (low <= high) {
            long mid = (low + high) / 2;

            if(isPossible(books, n, m, mid)){
                result = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return result;
    }

    static boolean isPossible(long[] books, long n, long m, long limit){

        int count = 1;
        long sum = 0;

        for(int i=0; i<n; i++){
            if(books[i] > limit){
                return false;
            }else if((sum + books[i]) > limit){
                count++;
                sum = books[i];
                if(count > m)
                    return false;
            }else{
                sum += books[i];
            }
        }
        return true;
    }

    static long findSum(long[] books){

        long totalPages = 0;
        for(long count : books){
            totalPages += count;
        }
        return totalPages;
    }

    static long findMax(long[] books){

        long largest = -1;
        for(long x: books){
            largest = Math.max(x, largest);
        }
        return largest;
    }

    // approach 2: optimised

    static long allocateBooksToStudents(long[] books, int N, int M) {
        if (M > N) return -1;

        long low = 0, high = 0;
        for (long b: books) {
            high += b;
        }

        long result = -1;
        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (isPossible(books, N, M, mid)) {
                result = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return result;
    }

    private static boolean isPossible(long[] books, int N, int M, long limit){
        int count = 1;
        long sum = 0;
        for (int i = 0; i < N; i++) {
            if (books[i] > limit) {
                return false;
            } if ((sum + books[i]) > limit) {
                count++;
                sum = books[i];
                if (count > M)
                    return false;
            } else {
                sum += books[i];
            }
        }
        return count <= M;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // number of books
        int m = sc.nextInt(); // number of students

        long[] books = new long[n];
        for (int i = 0; i < n; i++) {
            books[i] = sc.nextLong();
        }

        long maxPages = allocateBooks(books, n, m);
        System.out.println(maxPages);
    }
}
