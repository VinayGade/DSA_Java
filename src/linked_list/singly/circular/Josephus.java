package linked_list.singly.circular;

// Josephus Problem

/*
solve the famous Josephus problem using circular linked list

There are N people standing in circle like 1 -> 2 -> 3 -> ... -> N-1 and there is a knife
Whoever has the knife kills the person next to them and hands over the knife.
 if 2 has the knife in 1->2->3->1 then 2 kills 3 and hands  over the knife to 1.
 This process continues until there is only one person left. i.e., there is no one left to kill.
  This last person is deemed as the winner.
  Initially the knife is with person 1.

Given : N. Determine the winner.
Note - You are given a circular linked list containing elements from 1 to N with head initially at 1.
output a single integer denoting the winner.

input:
2
5
4

output:
3
1

explanation:
For n=5, the moves are as followed (the person in bracket holds the knife):

(1)->2->3->4->5->1    1 kills 2 and hands  over the knife to 3.

1->(3)->4->5->1       3 kills 4 and hands  over the knife to 5.

1->3->(5)->1          5 kills 1 and hands  over the knife to 3.

(3)->5                3 kills 5 and 3 is the only person left. Hence Winner = 3
* */

import java.util.Scanner;

public class Josephus {

    private static class MyCircularList {

        private class node {
            int value;
            node next;

            public node(int val) {
                this.value = val;
                this.next = null;
            }
        }

        node head;
        node tail;

        public MyCircularList(){
            head=null;
            tail=null;
        }

        public void insertAtEnd(int val){

            node newnode = new node(val);

            if(this.head==null){
                this.head = newnode;
                this.tail = newnode;
            }
            else{
                this.tail.next = newnode;
                this.tail = newnode;
            }
            this.tail.next=head;
        }

        int solveJosephus(){
            node current = this.head;
            while(current.next != current){
                node knifePass = current.next.next;

                if(current.next == head){
                    head = knifePass;
                }
                current.next = knifePass;
                current = current.next;
            }
            return current.value;
        }

        public void solution(){
            int winner = solveJosephus();
            System.out.println(winner);
        }
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t>0){
            int n = sc.nextInt();
            MyCircularList list = new MyCircularList();
            for (int i=1 ; i<=n ; i++) {
                list.insertAtEnd(i);
            }
            list.solution();
            t--;
        }
    }
}
