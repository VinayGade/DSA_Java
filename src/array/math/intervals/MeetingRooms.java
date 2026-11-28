package array.math.intervals;

import org.jetbrains.annotations.NotNull;

import java.util.*;

// LeetCode 252 : N meetings in one room

/*
You are given timings of n meetings in the form of (start[i], end[i]) where
start[i] is the start time of meeting i and end[i] is the finish time of meeting i.
Return the maximum number of meetings that can be accommodated in a single meeting room,
when only one meeting can be held in the meeting room at a particular time.

Note: The start time of one chosen meeting can't be equal to the end time of the other chosen meeting.

Input: n = 6, start[] = [1, 3, 0, 5, 8, 5], end[] =  [2, 4, 6, 7, 9, 9]
Output: 4
Explanation: Maximum four meetings can be held with given start and end timings.
The meetings are - (1, 2), (3, 4), (5,7) and (8,9)

Input: n = 3, start[] = [10, 12, 20], end[] = [20, 25, 30]
Output: 1
Explanation: Only one meetings can be held with given start and end timings.

* */

/*
Given an array of meeting time intervals where intervals[i] = [starti, endi],
determine if a person could attend all meetings.

Input: intervals = [[0,30],[5,10],[15,20]]
Output: false

Input: intervals = [[7,10],[2,4]]
Output: true
*
* */
class Meeting implements Comparable<Meeting>{
    int start;
    int end;

    Meeting(int start, int end){
        this.start = start;
        this.end = end;
    }

    @Override
    public int compareTo(@NotNull Meeting meeting) {
        return this.end - meeting.end;
    }
}

public class MeetingRooms {

    static boolean canAttendMeetings(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        for (int i = 1; i < intervals.length; ++i) {
            int[] a = intervals[i - 1];
            int[] b = intervals[i];
            if (a[1] > b[0]) {
                return false;
            }
        }
        return true;
    }

    static boolean canAttend(int[][] arr) {

        Arrays.sort(arr, (x, y) -> x[0] - y[0]);

        int start = arr[0][0];
        int end = arr[0][1];

        int i=0;

        for(int[] meeting: arr){
            if(i >= 1){
                if(meeting[0] < end){
                    return false;
                }
            }
            start = meeting[0];
            end = meeting[1];
            i++;
        }
        return true;
    }

    // Function to find the maximum number of meetings that can
    // be performed in a meeting room.
    static int maxMeetings(int n, int start[], int end[]) {
        Meeting[] meetings = new Meeting[n];

        for(int i=0; i<n; i++){
            meetings[i] = new Meeting(start[i], end[i]);
        }

        Arrays.sort(meetings, Comparator.comparingInt(a -> a.end));

        int count = 1;
        int endTime = meetings[0].end;

        for(int i=1; i<n; i++){
            if(meetings[i].start > endTime){
                count++;
                endTime = meetings[i].end;
            }
        }

        return count;
    }

    static boolean canAttendAllMeetings(int[][] intervals){

        // intervals[i][j]  ... i : start_time, j : end_time

        Arrays.sort(intervals, (interval1, interval2) -> interval1[0] - interval2[0]);

        int n = intervals.length;
        for(int i=1; i<n; i++){
            if(intervals[i][0] < intervals[i-1][1])
                return false;
        }
        return true;
    }

    // Maximum Meetings in One Room

    /*

    Given two arrays s[] and f[], where s[i] denotes the start time and
    f[i] denotes the finish time of the i-th meeting.
    There is only one meeting room, find the maximum number of meetings
    that can be scheduled in the room such that no two selected meetings
    overlap in time. Return the indices(1-based) of the selected meetings
    in sorted (increasing) order.

    Note: If two meetings can be chosen for the same slot
          then choose meeting that finishes earlier.

    Input: s[] = [1, 3, 0, 5, 8, 5], f[] = [2, 4, 6, 7, 9, 9]
    Output: [1, 2, 4, 5]
    Explanation:
    We can attend the 1st meeting from (1 to 2),
    then the 2nd meeting from (3 to 4), then the 4th meeting from (5 to 7),
    and the last meeting we can attend is the 5th from (8 to 9).
    It can be shown that this is the maximum number of meetings we can attend.

    * */

    public static List<Integer> findMaxMeetings(int[] start, int[] end) {
        int n = start.length;

        Meeting[] pairs = new Meeting[n];
        Map<Meeting, Integer> positions = new HashMap<>();

        for(int i = 0; i < n; i++){
            pairs[i] = new Meeting(start[i], end[i]);
            positions.put(pairs[i], i+1);
        }

        Arrays.sort(pairs);

        List<Integer> meetings = new ArrayList<>();
        meetings.add(positions.get(pairs[0]));
        Meeting current = pairs[0];

        for(int i=1; i<n; i++){
            if(current.end < pairs[i].start){
                meetings.add(positions.get(pairs[i]));
                current = pairs[i];
            }
        }

        Collections.sort(meetings);
        return meetings;
    }

    public static void main(String[] args) {
        int[][] intervals = {{0,30},{5,10},{15,20}};
        String canAttend = canAttendMeetings(intervals) ? "YES" : "NO";
        System.out.println(canAttend);

        int[][] intervals2 = {{0,15}, {70,75}, {30,50}, {20,25}, {80,100}};

        boolean can = canAttendAllMeetings(intervals2);
        System.out.println(can ? "YES": "NO");

        int n = 6;
        int start[] = {1, 3, 0, 5, 8, 5};
        int end[] =  {2, 4, 6, 7, 9, 9};
        int meetingAttendanceCount = maxMeetings(n, start, end);
        System.out.println("Meeting Attendance = "+meetingAttendanceCount);

        int s[] = {1, 3, 0, 5, 8, 5};
        int f[] = {2, 4, 6, 7, 9, 9};

        List<Integer> meetings = findMaxMeetings(s, f);

        for(Integer index: meetings)
            System.out.print(index + " ");
    }
}
