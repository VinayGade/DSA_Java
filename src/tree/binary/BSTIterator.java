package tree.binary;

import java.util.Stack;

public class BSTIterator {

    private Stack<TreeNode> stack;

    public BSTIterator(){

    }
    public BSTIterator(TreeNode root) {
        this.stack = new Stack <>();
        pushLeft(root);
    }

    void pushLeft(TreeNode node) {
        while (node != null) {
            stack.push(node);
            node = node.left;
        }
    }

    public int next() { // find inorder successor

        if (hasNext()) {
            TreeNode node = stack.pop();
            if (node.right != null) {
                pushLeft(node.right);
            }
            return node.data;
        }
        return -1;
    }

    public boolean hasNext() {

        return !stack.isEmpty();
    }
}
