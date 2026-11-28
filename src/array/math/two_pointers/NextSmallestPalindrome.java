package array.math.two_pointers;

/*
Next Smallest Palindrome

Given a number, in the form of an array num[] containing digits from 1 to 9(inclusive).
Find the next smallest palindrome strictly larger than the given number.

Input: num[] = [9, 4, 1, 8, 7, 9, 7, 8, 3, 2, 2]
Output: [9, 4, 1, 8, 8, 0, 8, 8, 1, 4, 9]
Explanation: Next smallest palindrome is 9 4 1 8 8 0 8 8 1 4 9.

Input: num[] = [2, 3, 5, 4, 5]
Output: [2, 3, 6, 3, 2]
Explanation: Next smallest palindrome is 2 3 6 3 2.
* */

import java.util.Vector;

public class NextSmallestPalindrome {

    // incorrect
    static int[] nextPalindrome(int[] arr) {

        int n = arr.length;

        int mid = n/2;

        int midElement = (arr[mid] == 9) ? 0 : arr[mid] + 1;

        int[] pal = new int[n];

        pal[mid] = midElement;

        int m = mid;
        int i = 0;
        while(i < m){
            if(i == (m-1) && midElement == 0){
                pal[i] = arr[i] + 1;
                break;
            }
            pal[i] = arr[i];
            i++;
        }

        int k = i;
        for(int j = mid+1; j<n; j++){
            pal[j] = pal[k];
            k--;
        }
        return pal;
    }

    // correct logic
    static int[] nextPalindromeNumber(int[] num) {
        int n = num.length;

        // Step 1: check if all 9s
        boolean all9 = true;
        for (int d : num) {
            if (d != 9) {
                all9 = false;
                break;
            }
        }

        if (all9) {
            int[] res = new int[n + 1];
            res[0] = 1;
            res[n] = 1;
            return res;
        }

        int[] pal = num.clone();

        // Step 2: mirror left to right
        for (int i = 0; i < n / 2; i++) {
            pal[n - 1 - i] = pal[i];
        }

        // Step 3: check if mirrored > original
        boolean greater = false;
        for (int i = 0; i < n; i++) {
            if (pal[i] > num[i]) {
                greater = true;
                break;
            } else if (pal[i] < num[i]) {
                break;
            }
        }

        if (greater) return pal;

        // Step 4: increment middle and propagate carry
        int carry = 1;
        int mid = n / 2;

        if (n % 2 == 1) {
            pal[mid] += 1;
            carry = pal[mid] / 10;
            pal[mid] %= 10;
            mid--;
        } else {
            mid = mid - 1;
        }

        // propagate carry to left
        while (mid >= 0 && carry > 0) {
            pal[mid] += carry;
            carry = pal[mid] / 10;
            pal[mid] %= 10;
            mid--;
        }

        // Step 5: mirror again
        for (int i = 0; i < n / 2; i++) {
            pal[n - 1 - i] = pal[i];
        }

        return pal;
    }

    // O(1) Space Java Code (In-place)

    static int[] findNextPalindrome(int[] num) {
        int n = num.length;

        // Step 1: Check if all 9s
        boolean all9 = true;
        for (int d : num) {
            if (d != 9) {
                all9 = false;
                break;
            }
        }

        if (all9) {
            int[] res = new int[n + 1];
            res[0] = 1;
            res[n] = 1;
            return res;
        }

        // Step 2: Check if left side is smaller
        int i = n / 2 - 1;
        int j = (n % 2 == 0) ? n / 2 : n / 2 + 1;

        boolean leftSmaller = false;

        // skip equal middle part
        while (i >= 0 && num[i] == num[j]) {
            i--;
            j++;
        }

        if (i < 0 || num[i] < num[j]) {
            leftSmaller = true;
        }

        // Step 3: Mirror left to right
        while (i >= 0) {
            num[j] = num[i];
            i--;
            j++;
        }

        // Step 4: If left was smaller, handle carry
        if (leftSmaller) {
            int carry = 1;
            int mid = n / 2;

            // odd length → increment middle
            if (n % 2 == 1) {
                num[mid] += carry;
                carry = num[mid] / 10;
                num[mid] %= 10;
                i = mid - 1;
                j = mid + 1;
            } else {
                i = mid - 1;
                j = mid;
            }

            // propagate carry
            while (i >= 0 && carry > 0) {
                num[i] += carry;
                carry = num[i] / 10;
                num[i] %= 10;

                num[j] = num[i]; // mirror immediately
                i--;
                j++;
            }
        }

        return num;
    }

    void generateNextPalindromeUtil(int num[], int n) {
        int mid = n / 2;
        int i = mid - 1;
        int j = (n % 2 == 0) ? mid : mid + 1;
        boolean leftSmaller = false;

        while (i >= 0 && num[i] == num[j]) {
            i--;
            j++;
        }

        if (i < 0 || num[i] < num[j]) {
            leftSmaller = true;
        }

        while (i >= 0) {
            num[j++] = num[i--];
        }

        if (leftSmaller) {
            int carry = 1;

            if (n % 2 == 1) {
                num[mid] += 1;
                carry = num[mid] / 10;
                num[mid] %= 10;
            }

            i = mid - 1;
            j = (n % 2 == 0) ? mid : mid + 1;

            while (i >= 0) {
                num[i] = num[i] + carry;
                carry = num[i] / 10;
                num[i] %= 10;
                num[j] = num[i];
                i--;
                j++;
            }
        }
    }

    // alternative approach

    Vector<Integer> generateNextPalindrome(int num[], int n) {
        Vector<Integer> ans = new Vector<>();
        if(isAll9(num, n)){
            ans.add(1);
            for(int i = 0; i < n - 1; i++) {
                ans.add(0);
            }
            ans.add(1);
        } else {
            generateNextPalindromeUtil(num, n);
            for(int i = 0; i < n; i++) {
                ans.add(num[i]);
            }
        }
        return ans;
    }

    boolean isAll9(int num[], int n) {
        for (int i = 0; i < n; i++) {
            if (num[i] != 9) {
                return false;
            }
        }
        return true;
    }

    // Ultra-Compact Competitive Version

    static int[] fetchNextPalindrome(int[] num) {
        int n = num.length;

        // all 9s
        boolean all9 = true;
        for (int d : num) {
            if (d != 9) {
                all9 = false;
                break;
            }
        }
        if (all9) {
            int[] res = new int[n + 1];
            res[0] = res[n] = 1;
            return res;
        }

        int i = n/2 - 1;
        int j = (n % 2 == 0) ? n/2 : n/2 + 1;

        // find mismatch
        while (i >= 0 && num[i] == num[j]) {
            i--;
            j++;
        }

        boolean leftSmaller = (i < 0 || num[i] < num[j]);

        // mirror
        while (i >= 0) {
            num[j++] = num[i--];
        }

        // fix if needed
        if (leftSmaller) {
            int carry = 1;
            int mid = n/2;

            if (n % 2 == 1) {
                num[mid] += carry;
                carry = num[mid] / 10;
                num[mid] %= 10;
                i = mid - 1;
                j = mid + 1;
            } else {
                i = mid - 1;
                j = mid;
            }

            while (i >= 0 && carry > 0) {
                num[i] += carry;
                carry = num[i] / 10;
                num[i] %= 10;

                num[j++] = num[i--]; // mirror inline
            }
        }

        return num;
    }

    public static void main(String[] args) {

        int [] arr = {9, 4, 1, 8, 7, 9, 7, 8, 3, 2, 2};

        System.out.println("Given number : ");

        int n = arr.length;

        for(int i=0; i<n; i++){
            System.out.print(arr[i]+" ");
        }

        int [] palindrome = nextPalindromeNumber(arr);

        System.out.println("\nNext Palindrome number : ");

        for(int i=0; i<n; i++){
            System.out.print(palindrome[i]+" ");
        }
    }
}
