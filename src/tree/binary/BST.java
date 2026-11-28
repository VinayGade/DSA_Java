package tree.binary;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

public class BST {

    static void traverse(TreeNode root){
        BSTIterator treeIterator = new BSTIterator(root);
        while(treeIterator.hasNext()){
            int nodeData = treeIterator.next();
            System.out.print(nodeData+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int [] values = {5,1 ,3, 4, 2, 7, 10, 12, 15, 20};

        BinarySearchTree bst = new BinarySearchTree();
        TreeNode root = null;

        for(int i:values){
            root = bst.insert(root, i);
        }

        System.out.println("\nDisplay Tree inorder :");
        bst.inOrderTraversal(root);

        System.out.println("\nSearch 5 in Tree :");
        String result = bst.search(root, 5) ? "FOUND" : "NOT FOUND";
        System.out.println(result);

        System.out.println("\nSearch 12 in Tree :");
        String present = bst.searchNode(root, 12) ? "FOUND" : "NOT FOUND";
        System.out.println(present);

        System.out.println("\nTraverse Binary Search Tree using BSTIterator:");

        traverse(root);

        System.out.println("\nPre-Order traversal:");

        List<Integer> pre_order_data = bst.preorder(root);

        for(int node_data: pre_order_data){
            System.out.print(node_data+" ");
        }

        System.out.println("\nPost-Order traversal:");

        List<Integer> post_order_data = bst.postorder(root);

        for(int node_data: post_order_data){
            System.out.print(node_data+" ");
        }

        System.out.println("\nBefore Delete : Display Tree inorder :");
        bst.inOrderTraversal(root);

        System.out.println("\nBefore Delete : Display Tree range (4, 15) :");
        bst.printInRange(root, 4, 15);
        System.out.println("\nSum of Tree range (4, 15) ="+bst.rangeSumBST(root, 4, 15));

        // LeetCode 653. Two Sum IV - Input is a BST
        System.out.println("\n LeetCode 653. Two Sum IV:" +
                "\nGiven the root of a binary search tree and an integer k" +
                "\nreturn true if there exist two elements in the BST such that" +
                "\ntheir sum is equal to k, or false otherwise.");

        String foundSum = bst.findTargetTwoSum(root, 25) ? "YES" : "NO";
        System.out.println("Found sum 25 ? " + foundSum);

        System.out.println("\nHeight of BST before deletion="+bst.height(root));

        System.out.println("\nBefore Delete nodes count in BST :"+bst.size(root));

        System.out.println("\nis Balanced BST ="+bst.isBalanced(root));

        System.out.println("\nLevel Order Traversal BST before Deletion:");

        bst.levelOrder(root);

        System.out.println("\nLevel Order Path of BST before Deletion: ");
        bst.levelOrderPath(root);

        System.out.println("\nInorder Traversal of BST before Deletion: ");
        bst.inOrderTraversal(root);

        System.out.println("\n\n * * * * Delete nodes 15 and 7 from Tree :");

        int key = 15;

        bst.delete(root, key);

        System.out.println("\nAfter deleting Node "+key+" : Display Tree inorder ");
        bst.inOrderTraversal(root);

        key = 7;

        bst.deleteNode(root, key);

        System.out.println("\n* * * * * After Delete Node "+key+" : Display Tree inorder :");
        bst.inOrderTraversal(root);

        System.out.println("\nAfter Delete nodes count in BST :"+bst.size(root));

        System.out.println("\nLevel Order Traversal BST after Deletion:");

        bst.levelOrder(root);

        System.out.println("\nLevel Order Path of BST after Deletion: ");
        bst.levelOrderPath(root);

        // replace key node with value
        int target = 20;
        int value = 25;
        bst.replaceInBST(root, target, value);

        System.out.println("\n* * * * * After Replacement Node "+target+" with value "+value+" Display Tree inorder :");
        bst.inOrderTraversal(root);

        System.out.println("\n* insert node 20 and 30 into BST");

        bst.insertIntoBST(root, 20);
        bst.insertIntoBST(root, 30);

        System.out.println("\n* * * * * After insertion Nodes 20 and 30 Display Tree inorder :");
        List<Integer> inorder = bst.inorder(root);

        for(int node: inorder)
            System.out.print(node+" ");

        System.out.println("\n\nfind parent of nodes Tree :");

        System.out.println("\n Root Node of BST = "+root.data);

        System.out.println("\nparent(20) = "+bst.parent(root, 25));
        System.out.println("\nparent(10) = "+bst.parent(root, 10));

        TreeNode parent = bst.searchParentRecursive(root, 2);

        if (parent == null) {
            throw new NoSuchElementException("Parent not found (either key not present or key is root)");
        }

        System.out.println("\nparent(2) = "+parent.data);

        System.out.println("\nparent(1) = "+bst.parent(root, 1));
        System.out.println("\nparent(12) = "+bst.parent(root, 12));

        parent = bst.searchParentRecursive(root, 3);

        System.out.println("\nparent(3) = "+parent.data);

        parent = bst.searchParentRecursive(root, 5); // root.data == 5

        /*
        if (parent == null) {
            throw new NoSuchElementException("Parent not found (either key not present or key is root)");
        }
        else {
            System.out.println("\nparent(5) = " + parent.data);
        }*/

        System.out.println("\n\nfind Inorder successors of nodes in Tree :");

        TreeNode successor2 = bst.findSuccessor(root, 2);
        System.out.println("\nsuccessor(2) = "+successor2.data);

        TreeNode successor5 = bst.findSuccessor(root, 5);
        System.out.println("\nsuccessor(5) = "+successor5.data);

        System.out.println("\n\nfind Inorder predecessors of nodes in Tree :");

        TreeNode predecessor10 = bst.findPredecessor(root, 10);
        System.out.println("\npredecessor(10) = "+predecessor10.data);

        TreeNode predecessor20 = bst.findPredecessor(root, 20);
        System.out.println("\npredecessor(20) = "+predecessor20.data);

        int predecessor4 = bst.getPredecessor(root, 4);
        System.out.println("\npredecessor(4) = "+predecessor4);

        int predecessor12 = bst.getPredecessor(root, 12);
        System.out.println("\npredecessor(12) = "+predecessor12);

        System.out.println("\nfind sibling of nodes Tree :");

        System.out.println("\nsibling(10) = "+bst.findSibling(root, 10));
        System.out.println("\nsibling(4) = "+bst.findSibling(root, 4));
        System.out.println("\nsibling(2) = "+bst.findSibling(root, 2));
        System.out.println("\nsibling(1) = "+bst.findSibling(root, 1));
        System.out.println("\nsibling(5) = "+bst.findSibling(root, 5));
        System.out.println("\nsibling(20) = "+bst.findSibling(root, 20));
        System.out.println("\nsibling(3) = "+bst.findSibling(root, 3));
        System.out.println("\nsibling(12) = "+bst.findSibling(root, 12));

        System.out.println("\n find depths of nodes Tree :");

        System.out.println("\ndepth(10) = "+bst.depth(root, 10));
        System.out.println("\ndepth(4) = "+bst.depth(root, 4));
        System.out.println("\ndepth(12) = "+bst.depth(root, 12));
        System.out.println("\ndepth(1) = "+bst.depth(root, 1));

        System.out.println("\ndepth(20) = "+bst.depth(root, 20));
        System.out.println("\ndepth(2) = "+bst.depth(root, 2));

        System.out.println("\ndepth(5) = depth(root) = "+bst.depth(root, 5));

        System.out.println("\nChildren of nodes in Tree :");

        Set<TreeNode> children = bst.children(root);
        System.out.println("\nchildren(5) = ");
        children.forEach(node -> System.out.print(" "+node.data));

        System.out.println("\ncount children(12) = "+bst.countChildren(new TreeNode(12)));

        System.out.println("\ncount children(1) = "+bst.countChildren(new TreeNode(1)));

        System.out.println("\nAfter Delete : Display Tree range (4, 15) :");
        bst.printInRange(root, 4, 15);
        System.out.println("\nSum of Tree range (4, 15) ="+bst.rangeSumBST(root, 4, 15));

        System.out.println("\nDisplay Tree range (6, 18) :");
        bst.printInRange(root, 6, 18);
        System.out.println("\nSum of Tree range (4, 15) ="+bst.rangeSumBST(root, 6, 18));

        System.out.println("\nHeight of BST after deletion="+bst.height(root));
        System.out.println("\nis Balanced BST ="+bst.isBalanced(root));

        System.out.println("\nSmallest element of BST ="+bst.smallest(root).data);

        System.out.println("\nLeftmost Leaf of BST ="+bst.leftMostLeaf(root).data);

        System.out.println("\nRightmost Leaf of BST ="+bst.rightMostLeaf(root).data);

        System.out.println("\nLargest element of BST ="+bst.largest(root).data);

        System.out.println("\nInorder traversal of BST:");

        bst.inOrderTraversal(root);

        int k = 3;

        System.out.println("\nk = "+k+", kth smallest element of BST ="+bst.kthSmallestNode(root, k));

        System.out.println("\nk = "+k+", kth largest element of BST ="+bst.kthLargest(root, k));

        //System.out.println("\nDiameter of BST = "+bst.diameterOfBinaryTree(root));

        System.out.println("\nLevel Order Traversal BST:");

        bst.levelOrder(root);

        System.out.println("\nk = "+k+", kth largest Level Sum = "
                +bst.kthLargestLevelSum(root, k));
    }
}
