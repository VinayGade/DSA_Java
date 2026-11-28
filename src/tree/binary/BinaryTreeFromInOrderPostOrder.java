package tree.binary;

import java.util.HashMap;
import java.util.Map;

/*
LeetCode 106. Construct Binary Tree from Inorder and Postorder Traversal

Construct binary tree from Inorder and Postorder

inorder = [4 2 5 1 6 3 7]
postorder = [4 5 2 6 7 3 1]

* */

public class BinaryTreeFromInOrderPostOrder {

    Map<Integer, Integer> indexMap;

    public TreeNode buildTree(int[] inorder, int[] postorder) {

        this.indexMap = new HashMap<>();

        for(int i=0; i<inorder.length; i++){
            indexMap.put(inorder[i], i);
        }

        return build(inorder, postorder, 0, inorder.length-1,
                0, postorder.length-1);
    }

    TreeNode build(int[] inorder, int[] postorder,
                   int inStart, int inEnd, int postStart, int postEnd){

        if(inStart > inEnd || postStart > postEnd){
            return null;
        }

        int rootVal = postorder[postEnd];
        TreeNode root = new TreeNode(rootVal);

        int inRootIndex = indexMap.get(rootVal);
        int leftSize = inRootIndex - inStart;

        root.left = build(inorder, postorder, inStart, inRootIndex-1,
                postStart, postStart + leftSize - 1);

        root.right = build(inorder, postorder, inRootIndex+1, inEnd,
                postStart + leftSize, postEnd-1);

        return root;
    }

    public static void main(String[] args) {

        BinaryTreeFromInOrderPostOrder obj = new BinaryTreeFromInOrderPostOrder();

        int[] inorder = {4, 2, 5, 1, 6, 3, 7};
        int[] postorder = {4, 5, 2, 6, 7, 3, 1};

        TreeNode root = obj.buildTree(inorder, postorder);

        BSTIterator iterator = new BSTIterator(root);

        while(iterator.hasNext()){
            System.out.print(iterator.next()+" ");
        }
    }
}
