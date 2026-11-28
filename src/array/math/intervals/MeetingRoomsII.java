package array.math.intervals;

import java.util.Arrays;

/*
LeetCode 253. Meeting Rooms II

Given two arrays start[] and end[] such that start[i] is the starting time of ith meeting and
end[i] is the ending time of ith meeting.
Return the minimum number of rooms required to attend all meetings.
Note: A person can also attend a meeting if it's starting time is same as the previous meeting's ending time.

Input: start[] = [1, 10, 7], end[] = [4, 15, 10]
Output: 1
Explanation: Since all the meetings are held at different times,
it is possible to attend all the meetings in a single room.

Input: start[] = [2, 9, 6], end[] = [4, 12, 10]
Output: 2
Explanation: 1st and 2nd meetings at one room but for 3rd meeting one another room required.

* */
public class MeetingRoomsII {

    static int minMeetingRooms(int[] start, int[] end) {
        int n = start.length;
        Arrays.sort(start);
        Arrays.sort(end);
        int result = 0;
        int count = 0;
        int s = 0;
        int e = 0;
        while (s < n) {
            if (start[s] < end[e]) {
                s++;
                count++;
            } else {
                e++;
                count--;
            }
            result = Math.max(result, count);
        }
        return result;
    }

    public static void main(String[] args) {
        int []start = {2, 9, 6};
        int []end = {4, 12, 10};
        int rooms = minMeetingRooms(start, end);
        System.out.println(rooms);
    }
}
