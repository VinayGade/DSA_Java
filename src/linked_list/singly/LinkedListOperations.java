package linked_list.singly;

public class LinkedListOperations {

    // LeetCode 23. Merge k Sorted Lists (Linked Lists)

    /*
    You are given an array of k linked-lists lists,
    each linked-list is sorted in ascending order.
    Merge all the linked-lists into one sorted linked-list and return it.

Input: lists = [[1,4,5],[1,3,4],[2,6]]
Output: [1,1,2,3,4,4,5,6]
Explanation: The linked-lists are:
[
  1->4->5,
  1->3->4,
  2->6
]
merging them into one sorted linked list:
1->1->2->3->4->4->5->6
    * */
    public static Node merge2Nodes(Node head1, Node head2) {

        Node dummy = new Node(-1);
        Node curr = dummy;

        while(head1 != null && head2 != null){

            if(head1.data <= head2.data){
                curr.next = head1;
                head1 = head1.next;
            }else{
                curr.next = head2;
                head2 = head2.next;
            }
            curr = curr.next;
        }

        if(head1 != null){
            curr.next = head1;
        }else{
            curr.next = head2;
        }

        return dummy.next;
    }

    public static Node mergeKLists(Node[] lists) {
        Node res = null;

        for(Node node: lists){
            res = merge2Nodes(res, node);
        }

        return res;
    }

    public static void main(String[] args) {

        LinkedList list = new LinkedList();

        list.insertBegin(20);
        list.insertBegin(10);
        list.insertEnd(40);
        list.insertAt(30, 2);
        list.insertEnd(50);
        list.insertEnd(80);
        list.insertEnd(90);
        list.insertEnd(100);
        list.appendToTail(list.getHead(),200);
        list.appendToTail(list.getHead(),500);
        list.appendToTail(list.getHead(),1000);

        list.traverse();

        System.out.println("\ncount = "+list.count());

        System.out.println("\n find 80 ?"+list.find(80));
        System.out.println("\n find 30 ?"+list.find(30));
        System.out.println("\n find 100 ?"+list.find(100));
        System.out.println("\n find 90 ?"+list.find(90));
        System.out.println("\n find 50 ?"+list.find(50));
        System.out.println("\n find 10 ?"+list.find(10));
        /*
        System.out.println("\n Reverse list : ");
        list.reverse();
         */
        list.deleteBegin();
        list.traverse();
        list.deleteEnd();
        System.out.println("\ncount = "+list.count());
        list.traverse();

        System.out.println("\n find 80 ?"+list.find(80));

        /*
        System.out.println("\n Reverse list : ");
        list.reverse();
         */

        list.replace(80,70);
        System.out.println("\n find 20 ?"+list.find(20));
        list.traverse();
        System.out.println("\n find 70 ?"+list.find(70));
        System.out.println("\n delete element 50 ?"+list.deleteElement(50));

        list.traverse();

        System.out.println("\n delete element at 3 ?"+list.deleteAt(3));

        list.insertEnd(200);
        list.insertBegin(5);

        list.traverse();
        System.out.println("\n Reverse list : ");
        list.reverse();
        list.traverse();

        System.out.println("\n find 20 ?"+list.find(20));
        System.out.println("\n find 90 ?"+list.find(90));

        System.out.println("\n Remove all nodes from list : ");
        list.deleteAll();

        System.out.println("\n Traverse empty list : ");
        list.traverse();

        Node head = new Node(1);
        list.setHead(head);

        //list.insertBegin(1);
        list.insertEnd(5);
        list.insertEnd(4);
        list.insertEnd(1);
        list.insertEnd(3);
        list.insertEnd(5);
        list.insertEnd(9);
        list.insertEnd(10);
        list.insertEnd(12);
        list.insertEnd(4);
        list.insertEnd(10);

        System.out.println("\n Traverse new list : ");
        list.traverse();

        /*
        System.out.println("\n Remove repeating nodes from unsorted list : ");
        list.removeRepeatingUnsorted(head);

        System.out.println("\n Traverse list after removing repeating nodes: ");
        list.traverse();

         */

        System.out.println("\n Remove Duplicate nodes from unsorted list : ");
        list.removeDuplicatesUnsorted(head);

        System.out.println("\n Traverse list after removing duplicates: ");
        list.traverse();

        /*
Input: lists = [[1,4,5],[1,3,4],[2,6]]
Output: [1,1,2,3,4,4,5,6]
Explanation: The linked-lists are:
[
  1->4->5,
  1->3->4,
  2->6
]
merging them into one sorted linked list:
1->1->2->3->4->4->5->6
        * */

        Node head1 = new Node(1);
        Node node2 = new Node(4);
        Node node3 = new Node(5);

        LinkedList list1 = new LinkedList();
        list1.setHead(head1);
        head1.setNext(node2);
        node2.setNext(node3);

        LinkedList list2 = new LinkedList();
        Node head2 = new Node(1);
        Node node22 = new Node(3);
        Node node23 = new Node(4);
        list2.setHead(head2);
        head2.setNext(node22);
        node22.setNext(node23);

        LinkedList list3 = new LinkedList();
        Node head3 = new Node(2);
        list3.setHead(head3);
        head3.setNext(new Node(6));

        Node[] lists = new Node[3];
        lists[0] = head1;
        lists[1] = head2;
        lists[2] = head3;

        System.out.println("\n\nOriginal lists : ");

        list1.traverse();
        list2.traverse();
        list3.traverse();

        // pass list of heads as argument
        Node finalHead = mergeKLists(lists);

        System.out.println("\n\nMerge all sorted k lists : ");
        Node temp = finalHead;

        while(temp != null){
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.print("null");

    }
}
