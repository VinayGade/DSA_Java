package graph.problems.dfs;

// LeetCode 841. Keys and Rooms

/*
There are n rooms labeled from 0 to n - 1 and all the rooms are locked except for room 0.
 Your goal is to visit all the rooms.
 However, you cannot enter a locked room without having its key.

 When you visit a room, you may find a set of distinct keys in it.
 Each key has a number on it, denoting which room it unlocks.
 you can take all of them with you to unlock the other rooms.

 Given an array rooms where rooms[i] is the set of keys that you can obtain
  if you visited room i, return true if you can visit all the rooms, or false otherwise.

  Input: rooms = [[1],[2],[3],[]]
Output: true
Explanation:
We visit room 0 and pick up key 1.
We then visit room 1 and pick up key 2.
We then visit room 2 and pick up key 3.
We then visit room 3.
Since we were able to visit every room, we return true.

Input: rooms = [[1,3],[3,0,1],[2],[0]]
Output: false
Explanation: We can not enter room number 2 since the only key that unlocks it is in that room.
* */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class KeysRooms {

    public static boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean[] visited = new boolean[rooms.size()];
        visited[0] = true;
        visit(visited, rooms, 0);
        for(boolean v: visited){
            if(!v)
                return false;
        }
        return true;
    }

    static void visit(boolean[] visited, List<List<Integer>> rooms, int i){
        for(int num: rooms.get(i)){
            if(!visited[num]){
                visited[num] = true;
                visit(visited, rooms, num);
            }
        }
    }

    public static void main(String[] args) {

        //int[][] rooms = {{1},{2},{3},{}};

        List<List<Integer>> rooms = new ArrayList<>();

        List<Integer> room1 = new ArrayList<>();
        room1.add(1);
        rooms.add(room1);

        List<Integer> room2 = new ArrayList<>();
        room2.add(2);
        rooms.add(room2);

        List<Integer> room3 = new ArrayList<>();
        room3.add(3);
        rooms.add(room3);

        List<Integer> room4 = new ArrayList<>();
        rooms.add(room4);

        boolean result = canVisitAllRooms(rooms);

        System.out.print(result);
    }
}
