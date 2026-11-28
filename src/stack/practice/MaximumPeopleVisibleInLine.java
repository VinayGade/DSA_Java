package stack.practice;

import stack.practice.util.StackLL;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class MaximumPeopleVisibleInLine{

    // Brute - Force approach

    public int maxPeople(int[] arr) {

        int n = arr.length;

        int countLeft = 0;
        int countRight = 0;
        int count = 0;

        List<Integer> visible = new ArrayList<>();

        for(int i=0; i<n; i++){
            if(i > 0){
                countLeft = searchLeft(arr, i);
            }
            if(i < (n-1)){
                countRight = searchRight(arr, i, n);
            }
            count = countLeft + countRight + 1; // consider arr[index]
            visible.add(count);
        }

        int maxCount = 0;

        for(int x : visible){
            if(x > maxCount){
                maxCount = x;
            }
        }
        return maxCount;
    }

    int searchLeft(int[] arr, int index){
        int count = 0;
        int i = index-1;
        while(arr[i] < arr[index]){
            count++;
            if(i == 0){
                break;
            }
            i--;
        }
        return count;
    }

    int searchRight(int[] arr, int index, int n){
        int count = 0;
        int i = index+1;
        while(arr[i] < arr[index]){
            count++;
            if(i == (n-1)){
                break;
            }
            i++;
        }
        return count;
    }

    // Monotonous stack
    public static int maxPeopleVisible(int[] arr) {
        int n = arr.length;
        int[] left = new int[n];
        int[] right = new int[n];

        Stack<Integer> stack = new Stack<>();

        // LEFT visibility
        for (int i = 0; i < n; i++) {
            int count = 0;

            while (!stack.isEmpty() && arr[stack.peek()] < arr[i]) {
                stack.pop();
                count++;
            }

            if (!stack.isEmpty()) count++; // blocker

            left[i] = count;
            stack.push(i);
        }

        stack.clear();

        // RIGHT visibility
        for (int i = n - 1; i >= 0; i--) {
            int count = 0;

            while (!stack.isEmpty() && arr[stack.peek()] < arr[i]) {
                stack.pop();
                count++;
            }

            if (!stack.isEmpty()) count++;

            right[i] = count;
            stack.push(i);
        }

        int max = 0;
        for (int i = 0; i < n; i++) {
            max = Math.max(max, left[i] + right[i] + 1);
        }

        return max;
    }

    public int maxPeopleInLine(int[] arr) {

        int n = arr.length;
        int c = 1, max = 1, mp = 0;
        for(int i : arr){
            if(i > max){
                max = i;
                c = 1;
            }
            else if(i == max)
                c++;
        }

        if(c == 1)
            return n;

        StackLL s = new StackLL();
        List<Integer> gap = new ArrayList<>();
        for(int i=0;i<n;i++){
            if(arr[i] == max){
                gap.add(s.size());
                s.clear();
            }
            else
                s.push(arr[i]);
        }
        gap.add(s.size());
        for(int i=1;i<gap.size();i++){
            mp = Math.max(mp, (gap.get(i) + gap.get(i-1)));
        }
        return mp + 1;
    }
}
