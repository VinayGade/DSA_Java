package tree.binary.codechef;

import tree.binary.TreeNode;

public class Codechef {

    private static class MyBST{
        private class Node{
            int val;
            Node left;
            Node right;

            public Node(int val){
                this.val = val;
                this.left = null;
                this.right = null;
            }
        }

        Node root;

        public MyBST(){
            root=null;
        }

        public static boolean searchInBST(Node root, int key) {
            Node temp = root;
            while (temp != null) {
                if (temp.val == key) {
                    return true;
                } else if (key < temp.val) {
                    temp = temp.left;
                } else {
                    temp = temp.right;
                }
            }
            return false;
        }

        public void insert(int element){
            if(root==null){
                // Assigning first element of array as root
                root = new Node(element);
                return;
            }
            Node current = root;
            // We start traversal to insertion position from root
            while(true){
                if(element<current.val){
                    // If the value is lesser we find in left subtree where to insert
                    if(current.left==null){
                        System.out.printf("Inserting %d in left of %d\n",element,current.val);
                        current.left = new Node(element);
                        break;
                        // End the loop when insertion is done
                    }
                    else{
                        // Repeat the process for left subtree which is also a BST
                        current=current.left;
                    }
                }
                else{
                    if(current.right==null){
                        System.out.printf("Inserting %d in right of %d\n",element,current.val);
                        current.right = new Node(element);
                        break;
                    }
                    else{
                        current=current.right;
                    }
                }
            }
        }

        public static void printNodes(Node root) {
            inOrder(root);
        }

        public static void inOrder(Node root) {
            if (root == null) return;
            inOrder(root.left);
            System.out.print(root.val + " ");
            inOrder(root.right);
        }

        public static int maxNodeInBST(Node root) {
            Node current = root;
            while (current.right != null) {
                current = current.right;
            }
            return current.val;
        }
    }

    public static void main(String[] args) {
        int[] arr = new int[]{8,3,10,1,6,14};
        MyBST tree = new MyBST();
        for(int j : arr){
            tree.insert(j);
        }
        System.out.println("The BST is created!");
    }
}
