package linked_list.singly.flatten;

public class FlattenList {

    public Node flatten(Node root) {

        // Node node = root; // head node
        Node nextNode = root.next;

        while(nextNode != null){
            Node t = nextNode.next;
            mergeNode(root, nextNode);
            nextNode = t;
        }
        return root;
    }

    void mergeNode(Node a, Node b){

        Node last = null;
        while(a != null){
            if(a.data > b.data){
                swap(a, b);
            }
            if(a.bottom == null){
                last = a;
            }
            a = a.bottom;
        }
        last.bottom = b;
    }

    void swap(Node a, Node b){
        int temp = a.data;
        a.data = b.data;
        b.data = temp;
        while(b.bottom != null && b.data > b.bottom.data){
            temp = b.data;
            b.data = b.bottom.data;
            b.bottom.data = temp;
            b = b.bottom;
        }
    }

    public static void main(String[] args) {

        Node head = new Node(5);

        Node bottom1 = new Node(7);
        head.bottom = bottom1;

        Node bottom2 = new Node(8);
        bottom1.bottom = bottom2;

        Node next1 = new Node(10);
        head.next = next1;

        Node bottom21 = new Node(10);
        next1.bottom=bottom21;

        Node next2= new Node(19);
        next1.next = next2;

        Node bottom3= new Node(22);
        next2.bottom = bottom3;

        Node next3 = new Node(28);
        next2.next = next3;

        Node bottom31 = new Node(40);
        next3.bottom = bottom31;

        Node bottom32 = new Node(45);
        bottom31.bottom = bottom32;

        // flatten linked list
        FlattenList flattened = new FlattenList();
        Node node = flattened.flatten(head);

        /*
        while(node != null){
            System.out.print(node.data+" ");
            node = node.next;
        }
        */
    }
}
