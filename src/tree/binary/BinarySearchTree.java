package tree.binary;

import java.util.*;
import java.util.stream.Collectors;
import tree.binary.BSTIterator;

public class BinarySearchTree {

    TreeNode root;

    public TreeNode getRoot(){
        return root;
    }

    public BinarySearchTree(){
        root = null;
    }

    /*
    public BinarySearchTree(int data){
        root = new TreeNode(data);
    }
     */

    public boolean isEmpty(TreeNode root){
        return root == null;
    }

    public boolean isLeafNode(TreeNode node){
        return node != null && node.left == null && node.right == null;
    }

    public int countChildren(TreeNode node) {
        int count = 0;
        if(node.left != null)
            count++;
        if(node.right != null)
            count++;
        return count;
    }

    public Set<TreeNode> children(TreeNode node){
        Set<TreeNode> childNodes= new LinkedHashSet<>();  // maintain order ... leftChild, rightChild
        if(!isLeafNode(node)){
            if(node.left != null)
                childNodes.add(node.left);
            if(node.right != null)
                childNodes.add(node.right);
        }
        return childNodes;
    }

    public void inOrderTraversal(TreeNode root){
        if(root == null)
            return;

        inOrderTraversal(root.left);
        System.out.print(" "+root.data);
        inOrderTraversal(root.right);
    }

    public boolean search(TreeNode root, int key){
        if(root == null)
            return false;

        if(root.data == key)
            return true;
        else if(root.data > key)
            return search(root.left, key);
        else/* if(root.data < key) */
            return search(root.right, key);
    }

    //Iterative approach
    public boolean searchNode(TreeNode root, int key) {
        TreeNode temp = root;
        while (temp != null) {
            if (temp.data == key)
                return true;
            else if (key < temp.data)
                temp = temp.left;
            else
                temp = temp.right;
        }
        return false;
    }

    // LeetCode 700. Search in a Binary Search Tree

    /*
    given the root of a binary search tree (BST) and an integer val.
    Find the node in the BST that the node's value equals val and return the subtree rooted with that node.
    If such a node does not exist, return null.

Input: root = [4,2,7,1,3], val = 2
Output: [2,1,3]
    * */

    public TreeNode searchBST(TreeNode root, int key) {

        TreeNode temp = root;
        while(temp != null){
            if(key == temp.data){
                return temp;
            }else if(key < temp.data){
                temp = temp.left;
            }else{
                temp = temp.right;
            }
        }
        return null;
    }

    // Replace a 'key' node with its corresponding 'value:

    public void replaceInBST(TreeNode root, int key, int value) {

        TreeNode temp = root;
        while(temp != null) {
            if (key == temp.data) {
                temp.data = value;
                break;
            } else if (key < temp.data) {
                temp = temp.left;
            } else {
                temp = temp.right;
            }
        }
    }

    // recursive approach

    public int replace(TreeNode root, int key, int value){

        int result = -1;
        if(root == null)
            return result;

        if(root.data == key){
            root.data = value;
            result = root.data;
            return result;
        }

        else if(key < root.data){
            return replace(root.left, key, value);
        }

        else{
            return replace(root.right, key, value);
        }
    }

    public TreeNode insert(TreeNode root, int data) {

        if(root == null)
            root = new TreeNode(data);

        else if(data < root.data)
            root.left = insert(root.left, data);
        else
            root.right = insert(root.right, data);

        return root;
    }

    // insert TreeNode solution by HackerRank
    public static TreeNode insertTreeNode(TreeNode root,int data){
        if(root==null)
            return new TreeNode(data);

        else{
            TreeNode cur;
            if(data<=root.data){
                cur=insertTreeNode(root.left,data);
                root.left=cur;
            }
            else{
                cur=insertTreeNode(root.right,data);
                root.right=cur;
            }
            return root;
        }
    }

    // insert TreeNode solution by GFG
    TreeNode insertNode(TreeNode root, int key) {

        if(root == null){
            root = new TreeNode(key);
            return root;
        }
        if(key < root.data)
            root.left =  insertNode(root.left, key);
        else if(key > root.data)
            root.right =  insertNode(root.right, key);

        return root;
    }

    // LeetCode 701. Insert into a Binary Search Tree
    // insert node in an iterative way.
    public TreeNode insertIntoBST(TreeNode root, int key) {

        if(root == null) {
            return new TreeNode(key);
        }

        TreeNode curr = root;
        while(true){
            if(key < curr.data){

                if(curr.left == null){
                    curr.left = new TreeNode(key);
                    break;
                }
                curr = curr.left;
            } else {

                if(curr.right == null){
                    curr.right = new TreeNode(key);
                    break;
                }
                curr = curr.right;
            }
        }
        return root;
    }

    // iterative approach 2
    public void insertNodeIntoBST(TreeNode root, int key){

        TreeNode treeNode = new TreeNode(key);

        if(root == null){
            root = treeNode;
        }
        else{
            TreeNode temp = root;
            TreeNode parent;
            while(true){
                parent = temp;
                if(key < temp.data){
                    temp = temp.left;
                    if(temp == null){
                        parent.left = treeNode;
                    }
                }else{
                    temp = temp.right;
                    if(temp == null){
                        parent.right = treeNode;
                    }
                }
            }
        }
    }

    //  insert() method to also save the parent node:
    void insert(ParentKeeperTreeNode currentNode, final int value) {
        if (currentNode.left == null && value < currentNode.value) {
            currentNode.left = new ParentKeeperTreeNode(value);
            currentNode.left.parent = currentNode;
            return;
        }

        if (currentNode.right == null && value > currentNode.value) {
            currentNode.right = new ParentKeeperTreeNode(value);
            currentNode.right.parent = currentNode;
            return;
        }

        if (value > currentNode.value) {
            insert(currentNode.right, value);
        }

        if (value < currentNode.value) {
            insert(currentNode.left, value);
        }
    }

    public TreeNode delete(TreeNode root, int key){
        if(key < root.data)
            root.left = delete(root.left, key);

        else if(key > root.data)
            root.right = delete(root.right, key);

        else{  // key == root.data

            // case 1 : leaf node
            if(isLeafNode(root)) {

                /*
                if(key == root.data) {
                    root = null;
                    return root;
                }*/
                return null;
            }
            else{
                //case 2 : single child : left / right

                if(root.left == null)
                    return root.right;

                else if(root.right == null)
                    return root.left;

                else{
                    //case 3 : both children : left + right

                    TreeNode inorderSuccessor = smallest(root.right);
                    root.data = inorderSuccessor.data;
                    delete(root.right, inorderSuccessor.data);

                }
            }
        }
        return root;
    }

    // delete node in iterative way.

    public TreeNode deleteNode(TreeNode root, int key) {

        TreeNode curr = root;
        TreeNode prev = null;

        //check if key is present in BST
        while (curr != null && curr.data != key) {
            prev = curr;
            if (key < curr.data) {
                curr = curr.left;
            } else {
                curr = curr.right;
            }
        }

        //key not present
        if (curr == null) {
            return root;
        }

        // check if node to be deleted has at most 1 child ( <= 1 child )

        if (curr.left == null || curr.right == null) {
            TreeNode temp;

            // if left child does not exist

            if (curr.left == null)
                temp = curr.right;
            else
                temp = curr.left;

            // if node to be deleted is root
            if (prev == null)
                return temp;

            if (curr == prev.left)
                prev.left = temp;
            else
                prev.right = temp;
        } else {
            // check if node to be deleted has 2 children
            // (both left and right child present)

            TreeNode p = null;
            TreeNode temp = curr.right;

            while (temp.left != null) {
                p = temp;
                temp = temp.left;
            }

            if (p != null)
                p.left = temp.right;
            else
                curr.right = temp.right;

            curr.data = temp.data;
        }
        return root;
    }

    public TreeNode smallest(TreeNode root){   // left most leaf node
        TreeNode node = root;
        while(node.left!=null){
            node = node.left;
        }
        return node;
    }

    public TreeNode leftMostLeaf(TreeNode root){   // smallest
        if(root.left == null)
            return root;
        else
            return leftMostLeaf(root.left);
    }

    public TreeNode largest(TreeNode root){   // right most leaf node
        TreeNode node = root;
        while(node.right!=null){
            node = node.right;
        }
        return node;
    }

    public TreeNode rightMostLeaf(TreeNode root){   // largest
        if(root.right == null)
            return root;
        else
            return rightMostLeaf(root.right);
    }

    public void printInRange(TreeNode root, int x, int y) {

        int rangeSum =  0;
        if(root == null)
            return;

        /*
        else if(isLeaf(root))
            System.out.println(" "+root.data);

         */

        else{
            if(root.data >= x && root.data <= y){
                printInRange(root.left, x, y);
                System.out.print(" "+root.data);
                printInRange(root.right, x, y);
            }else if(root.data >= y){  // ... traverse left subtree
                printInRange(root.left, x, y);
            }else {  // root.data <= x   ... traverse right subtree
                printInRange(root.right, x, y);
            }
        }
    }

    // printInRange GFG solution
    public static ArrayList<Integer> printNearNodes(TreeNode root, int low, int high){

        ArrayList<Integer> range = new ArrayList<Integer>();
        inorderRange(root, low, high, range);
        return range;
    }

    static void inorderRange(TreeNode root,int low,int high, ArrayList<Integer> range){
        if(root==null)
            return;

        inorderRange(root.left,low,high, range);

        if(root.data>=low && root.data<=high)
            range.add(root.data);

        inorderRange(root.right, low, high, range);
    }

    // Count BST nodes that lie in a given range

    /*
    Given a Binary Search Tree (BST) and a range l-h (inclusive),
     your task is to return the number of nodes in the BST
      whose value lie in the given range.
    * */
    public static int getCountInRange(TreeNode root, int low, int high) {
        if (root == null) {
            return 0;
        }

        // Case 1: Current node is greater than the high limit.
        // Everything in the right subtree will be even bigger, so only search LEFT.
        if (root.data > high) {
            return getCountInRange(root.left, low, high);
        }

        // Case 2: Current node is smaller than the low limit.
        // Everything in the left subtree will be even smaller, so only search RIGHT.
        if (root.data < low) {
            return getCountInRange(root.right, low, high);
        }

        // Case 3: Current node is right in the range!
        // Count this node (1) + search both left and right subtrees.
        return 1 + getCountInRange(root.left, low, high) +
                getCountInRange(root.right, low, high);
    }

    // LeetCode 938. Range Sum of BST

    /*
    Given the root node of a binary search tree and two integers low and high,
  return the sum of values of all nodes with a value in the inclusive range [low, high].
    * */

    public int rangeSumBST(TreeNode root, int x, int y) {

        int rangeSum = 0;
        if (root != null) {

        /*
        else if(isLeaf(root))
            System.out.println(" "+root.data);

         */

            //else{
            if (root.data >= x && root.data <= y) {
                rangeSum += rangeSumBST(root.left, x, y);
                rangeSum += root.data;
                rangeSum += rangeSumBST(root.right, x, y);
            } else if (root.data >= y) {  // ... traverse left subtree
                rangeSum += rangeSumBST(root.left, x, y);
            } else {  // root.data <= x   ... traverse right subtree
                rangeSum += rangeSumBST(root.right, x, y);
            }
            //}
        }
        return rangeSum;
    }

    public int height(TreeNode root){
        if(root == null)
            return -1;
        else
            return 1 + Math.max(height(root.left), height(root.right));
    }

    // count nodes in BST
    public int size(TreeNode root){
        if(root == null)
            return 0;
        else
            return 1 + size(root.left) + size(root.right);
    }

    public boolean isBalanced(TreeNode root) {
        if(root == null) // empty tree
            return true;
        else
            return (Math.abs(height(root.left) - height(root.right))) < 2
                    && isBalanced(root.left)
                    && isBalanced(root.right);
    }

    //optimized way to check BST is balanced
    public boolean isBalancedOptimized(TreeNode root) {
        return checkHeight(root) != Integer.MIN_VALUE;
    }

    public int checkHeight(TreeNode root){
        if(root == null)
            return -1;
        int leftHeight = checkHeight(root.left);

        if(leftHeight == Integer.MIN_VALUE)
            return Integer.MIN_VALUE;

        int rightHeight = checkHeight(root.right);

        if(rightHeight == Integer.MIN_VALUE)
            return Integer.MIN_VALUE;

        int heightDiff = leftHeight - rightHeight;
        return (Math.abs(heightDiff) > 1)
                ? Integer.MIN_VALUE
                : Math.max(leftHeight, rightHeight) + 1;
    }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {

        if(isLeafNode(root) && subRoot.data == root.data)
            return true;
        else{
            List<Integer> inorder = inorderTraversal(root);
            if(isLeafNode(subRoot))
                return inorder.contains(subRoot.data);
            else{
                List<Integer> inorderSubtree = inorderTraversal(subRoot);
                return inorder.containsAll(inorderSubtree);
            }
        }
    }

    int findSubtree(TreeNode s, TreeNode t) {
        return isSubTree(s, t) ? 1 : 0;
    }

    // LeetCode 572. Subtree of Another Tree
    boolean isSubTree(TreeNode s, TreeNode t) {
        if (s == null)
            return false;
        if (isSame(s, t))
            return true;
        return isSubTree(s.left, t) || isSubTree(s.right, t);
    }

    // LeetCode 100. Same Tree
    boolean isSame(TreeNode s, TreeNode t) {
        if (s == null && t == null)
            return true;
        if (s == null || t == null)
            return false;
        if (s.data != t.data)
            return false;

        return isSame(s.left, t.left) && isSame(s.right, t.right);
    }

    public boolean isValidBST(TreeNode root) {

        if(root == null)
            return true;

        List<Integer> inorder = inorderTraversal(root);
        for(int i=0; i< inorder.size()-1;i++){
            if(inorder.get(i)>=inorder.get(i+1)){
                return false;
            }
        }
        return true;
    }

    // LeetCode 98. Validate Binary Search Tree
    public boolean checkBST(TreeNode root) {
        return checkBST(root, null, null);
    }

    boolean checkBST(TreeNode n, Integer min, Integer max){
        if(n == null)
            return true;

        if((min != null && n.data<=min) || (max != null && n.data>=max))
            return false;

        return checkBST(n.left, min, n.data) && checkBST(n.right, n.data, max);
    }

    public boolean isValid(TreeNode root) {
        return isBST(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    boolean isBST(TreeNode node, int min, int max) {

        if (node == null) {
            return true;
        }

        // STRICT inequality
        if (node.data <= min || node.data >= max) {
            return false;
        }

        return checkBST(node.left, min, node.data) &&
                checkBST(node.right, node.data, max);
    }

    // Approach 2:
    public static void isBST(TreeNode root) {
        if(isBinarySearchTree(root, Integer.MIN_VALUE, Integer.MAX_VALUE)){
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }
    }

    static boolean isBinarySearchTree(TreeNode node, int min, int max){
        if(node == null){
            return true;
        }
        if(node.data <= min || node.data >= max){
            return false;
        }else{
            return checkBinarySearchTree(node.left, min, node.data) &&
                    checkBinarySearchTree(node.right, node.data, max);
        }
    }

    static boolean checkBinarySearchTree(TreeNode node, Integer min, Integer max){
        if(node == null)
            return true;

        if((min != null && node.data <= min) || (max != null && node.data >=max)){
            return false;
        }
        else{
            return checkBinarySearchTree(node.left, min, node.data) &&
                    checkBinarySearchTree(node.right, node.data, max);
        }
    }

    // Approach 3: Clean Code (simple and easy)

    public static boolean check(TreeNode root, int maxi, int mini) {
        if (root == null) {
            return true;
        }
        if (root.data > maxi || root.data < mini) {
            return false;
        }
        return check(root.left, root.data, mini) && check(root.right, maxi, root.data);
    }

    public static void isBinarySearchTree(TreeNode root) {
        if (check(root, Integer.MAX_VALUE, Integer.MIN_VALUE)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    public static List<Integer> inorderTraversal(TreeNode root){
        List<Integer> inorder = new ArrayList<>();
        if(root != null){
            inorderTraversal(root.left);
            inorder.add(root.data);
            inorderTraversal(root.right);
        }
        return inorder;
    }

    private void inOrder(TreeNode root, List<Integer> nodes) {
        if (root == null)
            return;

        inOrder(root.left, nodes);
        nodes.add(root.data);
        inOrder(root.right, nodes);
    }

    public List<List<Integer>> getTraversals(TreeNode root) {
        List<Integer> in = new ArrayList<>();
        List<Integer> pre = new ArrayList<>();
        List<Integer> post = new ArrayList<>();

        inorder(root, in);
        preorder(root, pre);
        postorder(root, post);

        return Arrays.asList(in, pre, post);
    }

    private void inorder(TreeNode root, List<Integer> res) {
        if (root == null) return;
        inorder(root.left, res);
        res.add(root.data);
        inorder(root.right, res);
    }

    private void preorder(TreeNode root, List<Integer> res) {
        if (root == null) return;
        res.add(root.data);
        preorder(root.left, res);
        preorder(root.right, res);
    }

    private void postorder(TreeNode root, List<Integer> res) {
        if (root == null) return;
        postorder(root.left, res);
        postorder(root.right, res);
        res.add(root.data);
    }

    public int kthLargestNode(TreeNode root, int k) {
        List<Integer> nodes = new ArrayList<>();
        inOrder(root, nodes);
        if (k > nodes.size()) {
            throw new IllegalArgumentException("k is out of bounds");
        }
        return nodes.get(nodes.size() - k);
    }

    // TODO: Write methods to find kth largest and kth smallest Node in BST

    // kth Smallest Node element

    public int kthSmallest(TreeNode root, int k) {
        inorder(root, k);
        return result;
    }

    /*
    k-th Smallest in BST:
    Given a BST and an integer k, the task is to find the kth smallest element in the BST.
    If there is no kth smallest element present then return -1.
    * */

    public int kthSmallestElement(TreeNode root, int k) {
        if (root == null || k <= 0) {
            return -1;
        }

        Stack<TreeNode> stack = new Stack<>();
        TreeNode curr = root;
        int count = 0;

        while (curr != null || !stack.isEmpty()) {
            // Go to the leftmost node
            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }

            // Process the node
            curr = stack.pop();
            count++;

            // If k-th smallest is found
            if (count == k) {
                return curr.data;
            }

            // Move to the right subtree
            curr = curr.right;
        }

        // If k is greater than the number of nodes
        return -1;
    }

    // LeetCode 230. Kth Smallest Element in a BST

    /*
    Given the root of a binary search tree, and an integer k,
    return the kth smallest value (1-indexed) of
    all the values of the nodes in the tree.

    Input: root = [3,1,4,null,2], k = 1
    Output: 1

    Input: root = [5,3,6,2,4,null,null,1], k = 3
    Output: 3
    * */

    // using recursion : inorder find method

    public int kthSmallestTreeNode(TreeNode root, int k) {
        // code here
        List<Integer> list = new ArrayList<>();
        find(root,k,list);
        if(list.size() < k)
            return -1;
        return list.get(k-1);
    }
    private static void find(TreeNode root, int k, List<Integer> list){
        if(root == null)
            return;

        find(root.left,k,list);
        list.add(root.data);
        find(root.right,k,list);
    }

    // using stack (Efficient Approach)

    public int kthSmallestNode(TreeNode root, int k){

        if(root == null || k<= 0)
            return -1;

        Stack<TreeNode> stack = new Stack<>();

        TreeNode current = root;

        // Continue traversal while there are nodes to process
        while(current != null || !stack.isEmpty()){

            // Traverse to the leftmost node, pushing all nodes onto stack
            if(current != null){
                stack.push(current);
                current = current.left;
            }

            // Process node from stack when no more left children
            else{
                current = stack.pop();
                k--;
                if(k==0)
                    return current.data;

                current = current.right;
            }
        }
        return 0; // Return 0 if kth element not found (shouldn't happen with valid input)
    }

    // kth Largest Node element

    public int kthLargest(TreeNode root, int k){
        // checking the base case
        if (root == null)
            return -1;

        Stack <TreeNode> stack = new Stack <> ();

        TreeNode current = root;

        // traverse until the stack is not empty
        while(!stack.empty()|| current != null) {

            // if the currentNode is not null, push it into the stack
            if(current != null) {
                stack.push(current);

                // moving to the right subtree
                current = current.right;
            }
            else {
                // getting the top element of the stack
                current = stack.pop();

                // decrementing the value of k
                k--;
                if (k == 0) {
                    return current.data;
                }

                // moving to the left subtree
                current = current.left;
            }
        }
        return 0; // Return 0 if kth element not found (shouldn't happen with valid input)
    }

    // LeetCode 101. Symmetric Tree
    /*
    Given the root of a binary tree, check whether it is a mirror of itself (i.e., symmetric around its center).

    Note: Binary Tree CAN be Symmetric...
          Binary Search Tree CAN NOT be Symmetric...
    * */

    public boolean isSymmetric(TreeNode root) {

        if(root == null)
            return false;

        return isSymmetric(root.left, root.right);
    }

    boolean isSymmetric(TreeNode leftRoot, TreeNode rightRoot){

        if(leftRoot == null && rightRoot == null)
            return true;

        else if(leftRoot == null || rightRoot == null)
            return false;

        if(leftRoot.data != rightRoot.data)
            return false;

        if(!isSymmetric(leftRoot.left, rightRoot.right))
            return false;

        if(!isSymmetric(leftRoot.right, rightRoot.left))
            return false;

        return true;
    }

    // LeetCode 235. Lowest Common Ancestor of a Binary Search Tree
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q)     {

        if(root == null)
            return null;

        if(p.data < root.data && q.data < root.data)
            return lowestCommonAncestor(root.left, p, q);

        else if(p.data > root.data && q.data > root.data)
            return lowestCommonAncestor(root.right, p, q);

        return root;
    }

    TreeNode LCA(TreeNode root, int n1, int n2) {

        if(n1 < root.data && n2 < root.data)
            return LCA(root.left, n1, n2);

        else if(n1 > root.data && n2 > root.data)
            return LCA(root.right, n1, n2);

        else
            return root;

    }

    //First Common Ancestor (Lowest Common Ancestor : LCA)
    /*
    First Common Ancestor of given 2 nodes
    * */
    TreeNode FCA(TreeNode root, TreeNode p, TreeNode q){
        int delta = depth(root, p) - depth(root, q);          // difference in depth
        TreeNode first = delta > 0 ? q : p;       // shallower node
        TreeNode second = delta > 0 ? p : q;      // deeper node
        second = goUpBy(root, second, Math.abs(delta)); // move deeper node up

        //find where paths intersect.
        while(first != second && first != null && second != null){
            first = findParent(root, first);
            second = findParent(root, second);
        }
        return (first == null || second == null) ? null : first;
    }

    TreeNode goUpBy(TreeNode root, TreeNode node, int delta){
        while(delta > 0 && node != null){
            node = findParent(root, node);
            delta--;
        }
        return node;
    }

    int depth(TreeNode root, TreeNode node){
        int depth = 0;
        while(node != null){
            node = findParent(root, node);
            depth++;
        }
        return depth;
    }

    public int depth( TreeNode root, int key){

        if(root == null)
            return -(int)1e9;
        if(key == root.data)
            return 0;
        else
            return 1 + Math.max(
                    depth(root.left, key),
                    depth(root.right, key));
    }

    //LeetCode 230. Kth Smallest Element in a BST
    int c = 0;
    int result = Integer.MIN_VALUE;

    void inorder(TreeNode root, int k){
        if(root == null)
            return;
        inorder(root.left, k);
        c++;
        if(c == k) {
            result = root.data;
            return;
        }
        inorder(root.right, k);
    }

    boolean covers(TreeNode root, TreeNode node){
        if(root == null)
            return false;
        if(root == node)
            return true;
        return covers(root.left, node) || covers(root.right, node);
    }

    TreeNode commonAncestor(TreeNode root, TreeNode p, TreeNode q){
        if(!covers(root, p) || !covers(root, q))
            return null;
        else if(covers(p, q))
            return p;
        else if(covers(q, p))
            return q;

        // Traverse upwards until you find a node that covers q.
        TreeNode sibling = getSibling(root, p);
        TreeNode parent = findParent(root, p);

        while(!covers(sibling, q)){
            sibling = getSibling(root, parent);
            parent = findParent(root, parent);
        }
        return parent;
    }

    // Approach 3: Without parent
    TreeNode commonAncestorOptimized(TreeNode root, TreeNode p, TreeNode q){
        if(!covers(root, p) || !covers(root, q))
            return null;
        return ancestorHelper(root, p, q);
    }

    TreeNode ancestorHelper(TreeNode root, TreeNode p, TreeNode q){
        if(root == null || root == p || root == q)
            return root;

        boolean leftP = covers(root, p);
        boolean leftQ = covers(root, q);

        if(leftP != leftQ)
            return root;

        TreeNode child = leftP ? root.left : root.right;
        return ancestorHelper(child, p, q);
    }

    // next node of the given node in inorder path of BST
    public TreeNode inorderSuccessor(TreeNode root, TreeNode n){
        if(n == null)
            return null;

        /*
        * found right child
        * return leftmost (smallest) node of right subtree
        * */

        if(n.right != null)
            return smallest(n.right);
            //return leftMostLeaf(n.right);

        else{
            TreeNode q = n;
            TreeNode x = findParent(root, q);

            // Go up until we're on left instead of right
            while(x != null && x.left != q){
                q = x;
                x = findParent(root, x);
            }
            return x;
        }
    }

    public int parent(TreeNode root, int key){
        TreeNode child = new TreeNode(key);
        TreeNode parent = findParent(root, child);
        return parent!=null ? parent.data : -1;
    }

    public TreeNode findParent(TreeNode root, TreeNode child){
        if(root == null || child == null || isLeafNode(root))
            return null;      // since root doesn't have parent. root is parent of entire BST
        else if( (root.right != null && root.right.data == child.data) ||
                (root.left != null && root.left.data == child.data) )
            return root;
        else{
            TreeNode parent = findParent(root.right, child);
            if(parent == null)
                parent = findParent(root.left, child);
            return parent;
        }
    }

    public TreeNode getParent(TreeNode root, TreeNode parent, int key){
        if(root == null)
            return null;
        if(key == root.data)
            return parent;

        TreeNode left = getParent(root.left, root, key);
        TreeNode right = getParent(root.right, root, key);
        if(left == null && right == null)
            return null;
        else if(left == null)
            return right;
        return left;
    }

    // iterative approach to find parent using Deque
    public TreeNode searchParent(TreeNode current, int target){

        Deque<TreeNode> parentCandidates = new LinkedList<>();

        String notFoundMessage = "No parent found for the Target; " +
                "since the target is not present in the tree or "+
                "target is the root node...";

        if(current == null || current.data == target){
            // The root node does not have any parent
            throw new NoSuchElementException(notFoundMessage);
        }

        while(current != null || !parentCandidates.isEmpty()){
            while (current != null){
                parentCandidates.addFirst(current);
                current = current.left;
            }
            current = parentCandidates.pollFirst();
            if(target == current.left.data || target == current.right.data){
                return current;
            }
            current = current.right;
        }
        return null;
    }

    // * * * *Easy and Efficient recursive approach * * * *

    /*
    TreeNode parent(int target) throws NoSuchElementException {
        return searchParentRecursive(root, target);
    }
     */

    public TreeNode searchParentRecursive(TreeNode root, int key){

        /*
        if(root == null || root.data == key) {
            // The root node does not have any parent
            throw new NoSuchElementException("No parent found for the Target; " +
                    "since the target is not present in the tree or "+
                    "target is the root node...");
            //return null;
        }*/
        if(root == null){
            return null;
        }

        // Check if current node is parent of key
        if ((root.left != null && root.left.data == key) ||
                (root.right != null && root.right.data == key)) {
            return root;
        }

        // Traverse BST
        if(key < root.data){
            return searchParentRecursive(root.left, key);
        }else{
            return searchParentRecursive(root.right, key);
        }
    }

    // Optimized version
    public TreeNode searchParentRecursive_Optimized(TreeNode root, int key) {

        if (root == null) return null;

        if (key < root.data) {
            if (root.left != null && root.left.data == key) return root;
            return searchParentRecursive_Optimized(root.left, key);
        } else if (key > root.data) {
            if (root.right != null && root.right.data == key) return root;
            return searchParentRecursive_Optimized(root.right, key);
        }

        return null; // key == root.data → root has no parent
    }

    public int findSibling(TreeNode root, int key){
        if(root == null || root.data==key || isLeafNode(root))
            return -1;    // since root can't have sibling, root is parent of entire BST.
        else{
            TreeNode leftChild = root.left;
            TreeNode rightChild = root.right;

            if(leftChild != null && leftChild.data == key)
                return (rightChild != null) ? rightChild.data : -1;

            else if(rightChild != null && rightChild.data == key)
                return (leftChild != null) ? leftChild.data : -1;

            //if depth(BST) > 2 ... traverse left and right subtree to find sibling

            int sibling = -1;

            if(key < root.data  && leftChild != null)
                sibling = findSibling(leftChild, key);

            else if(key > root.data && rightChild != null)
                sibling = findSibling(rightChild, key);

            return sibling;
        }
    }

    TreeNode getSibling(TreeNode root, TreeNode node){
        TreeNode parent = findParent(root, node);
        if(node == null || parent == null)
            return null;
        return parent.left == node ? parent.right : parent.left;
    }

    // inorder successor of a node key
    TreeNode findSuccessor(TreeNode root, int key) {
        TreeNode successor = null;
        while (root != null) {
            if (key < root.data) {

                // potential successor
                successor = root;

                // look for smaller successors
                root = root.left;
            } else {
                root = root.right;
            }
        }
        return successor;
    }

    // Finding inorder predecessor of node key
    TreeNode findPredecessor(TreeNode root, int key) {
        TreeNode predecessor = null;
        while (root != null) {
            if (key > root.data) {

                // potential predecessor
                predecessor = root;

                // look for larger predecessors
                root = root.right;
            } else {
                root = root.left;
            }
        }
        return predecessor;
    }

    // correct approach
    public int getPredecessor(TreeNode root, int key) {
        TreeNode predecessor = null;

        while (root != null) {
            // If the key is greater than the root's value,
            // the root is a candidate for the predecessor.
            if (key > root.data) {
                predecessor = root;
                root = root.right;
            }
            // If the key is smaller or equal, the predecessor must be
            // in the left subtree.
            else {
                root = root.left;
            }
        }

        // Return -1 if no predecessor was found, otherwise return the value.
        return (predecessor == null) ? -1 : predecessor.data;
    }

    //LeetCode 199. Binary Tree Right Side View

    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> rightElements = new ArrayList<>();

        if(root != null){

            List<TreeNode> nodes = new ArrayList<>();
            nodes.add(root);

            while(!nodes.isEmpty()){

                int n = nodes.size();
                rightElements.add(nodes.get(0).data);

                while(n > 0){
                    TreeNode curr = nodes.get(0);
                    nodes.remove(0);

                    if(curr.right != null)
                        nodes.add(curr.right);

                    if(curr.left != null)
                        nodes.add(curr.left);

                    n--;
                }
            }

        }
        return rightElements;
    }

    // approach 2: Level Order Traversal (BFS)

    /*
    This method processes the tree level by level.
    1. Use a queue to perform a level-order traversal.
    2. For each level:
          Process all nodes in that level.
          Record the value of the last node processed.  (last node == rightmost node)

    3. Continue until the entire tree has been traversed.
    * */

    public List<Integer> rightSideViewBST(TreeNode root) {

        List<Integer> rightView = new ArrayList<>();

        if(root == null){
            return rightView;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while(!queue.isEmpty()){
            int n = queue.size();

            for(int i=0; i<n; i++){

                TreeNode node = queue.poll();

                if(i == (n-1))// rightmost node at that level
                    rightView.add(node.data);

                if(node.left != null)
                    queue.offer(node.left);

                if(node.right != null)
                    queue.offer(node.right);
            }
        }
        return rightView;
    }

    //LeetCode 993. Cousins in Binary Tree
    public boolean isCousins(TreeNode root, int x, int y) {

        int xDepth = depth(root, x);
        int yDepth = depth(root, y);

        if(xDepth != yDepth)
            return false;
        return getParent(root, null, x) != getParent(root, null, y);
    }

    public void levelOrder(TreeNode root){

        if(root != null && isLeafNode(root))
            System.out.print(root.data);
        else{
            List<List<Integer>> result = levelOrderTraversal(root);
            int depth = -1;
            for(List<Integer> level : result){
                depth++;
                System.out.print("\nlevel ["+depth+"] = [ ");
                for(int element : level){
                    System.out.print(element+" ");
                }
                System.out.print("]");
            }
        }
    }

    public void levelOrderPath(TreeNode root){

        if(root != null && isLeafNode(root))
            System.out.print(root.data);

        List<Integer> path = levelOrderTraversal(root).stream()
                .flatMap(list -> list.stream())
                .collect(Collectors.toList());

        path.forEach(element -> System.out.print(element+" "));
    }

    // LeetCode 637. Average of Levels in Binary Tree

    // iterative / recursive approach without using functional programming

    // Best and efficient approach

    public List<Double> averageOfAllLevels(TreeNode root) {

        Queue<TreeNode> levelQueue = new LinkedList<>();
        levelQueue.add(root);
        levelQueue.add(null);

        List<Double> avgList = new ArrayList<>();

        while (levelQueue.peek() != null) {

            double sum = 0;
            int nodes = 0;

            while (levelQueue.peek() != null) {

                TreeNode node = levelQueue.poll();
                sum += node.data;
                nodes++;

                if (node.left != null)
                    levelQueue.add(node.left);

                if (node.right != null)
                    levelQueue.add(node.right);
            }

            levelQueue.add(levelQueue.poll());
            avgList.add(sum / nodes);
        }
        return avgList;
    }

    // The Best and The Most Efficient approach

    public List<Double> averageOfAllLevelsBT(TreeNode root) {

        Queue<TreeNode> levelQueue = new LinkedList<>();
        List<Double> avgList = new ArrayList<>();

        if(root == null)
            return avgList;

        levelQueue.offer(root);

        while (!levelQueue.isEmpty()) {

            int levelSize = levelQueue.size();
            double sum = 0;

            for(int i=0; i<levelSize; i++){

                TreeNode node = levelQueue.poll();
                sum += node.data;

                if (node.left != null)
                    levelQueue.offer(node.left);

                if (node.right != null)
                    levelQueue.offer(node.right);
            }
            avgList.add(sum / levelSize);
        }
        return avgList;
    }


    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> averages = new LinkedList<>();
        if(root.left == null && root.right == null)
            averages.add((double)root.data);
        else{

            List<List<Integer>> levelOrderPath = levelOrderTraversal(root);

            for(List<Integer> level: levelOrderPath){
                if(level.size() == 1)
                    averages.add((double)level.get(0));
                else
                    averages.add(level.parallelStream()
                            .mapToInt(Integer::intValue)
                            .average()
                            .getAsDouble()
                    );
            }
        }
        return averages;
    }

    /* Function to print the average value of the
nodes on each level */
    void averageOfLevels() {
        //vector<float> res;

        // Traversing level by level
        Queue<TreeNode> q = new LinkedList<TreeNode> ();
        q.add(root);
        int sum = 0, count  = 0;

        while (!q.isEmpty()) {

            // Compute sum of nodes and
            // count of nodes in current
            // level.
            sum = 0;
            count = 0;
            Queue<TreeNode> temp = new LinkedList<TreeNode> ();
            while (!q.isEmpty()) {
                TreeNode n = q.peek();
                q.remove();
                sum += n.data;
                count++;
                if (n.left != null)
                    temp.add(n.left);
                if (n.right != null)
                    temp.add(n.right);
            }
            q = temp;
            System.out.print((sum * 1.0 / count) + " ");
        }
    }

    public List<List<Integer>> levelOrderTraversal(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        if (root == null) {
            return new ArrayList<>();
        }
        queue.add(root);
        while (!queue.isEmpty()) {
            List<Integer> level = new ArrayList<>();
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                level.add(node.data);
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            result.add(level);
        }
        return result;
    }

    // LeetCode 2583. Kth Largest Sum in a Binary Tree

    /*
    You are given the root of a binary tree and a positive integer k.
    The level sum in the tree is the sum of the values of the nodes that are on the same level.
    Return the kth largest level sum in the tree (not necessarily distinct).
    If there are fewer than k levels in the tree, return -1.
    Note that two nodes are on the same level if they have the same distance from the root.

    Input: root = [5,8,9,2,1,3,7,4,6], k = 2
Output: 13
Explanation: The level sums are the following:
- Level 1: 5.
- Level 2: 8 + 9 = 17.
- Level 3: 2 + 1 + 3 + 7 = 13.
- Level 4: 4 + 6 = 10.
The 2nd largest level sum is 13.

    * */

    // approach 1 : using Level Order Traverse (inefficient)

    public long kthLargestLevelSum(TreeNode root, int k) {

        List<List<Integer>> result = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        PriorityQueue<Long> heap = new PriorityQueue<>(Collections.reverseOrder());
        queue.add(root);
        while (!queue.isEmpty()) {
            long sum = 0;
            List<Integer> level = new ArrayList<>();
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                level.add(node.data);
                sum += node.data;
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            result.add(level);
            heap.offer(sum);
        }

        int i=0;
        while(i<(k-1)){
            heap.poll();
            i++;
        }

        Long kthLargestSum = heap.peek();

        if(kthLargestSum != null){
            return kthLargestSum;
        }
        return -1;
    }

    // More Optimised approach

    /*
    current approach is correct in logic, but it’s "heavy"
    because it stores every single node value in a List<List<Integer>>.

    For a large tree, this consumes a massive amount of memory ($O(N)$ space just for the values)
    that you don't actually need.
    To make it cleaner and more efficient, we should focus on "Calculate and Toss."
     We only care about the sum of each level, not the individual nodes.

     The Refined Strategy

     1. BFS for Level Sums: Use a standard Queue to traverse level by level.

     2. Use a Min-Heap of size $K$:

     Instead of storing all sums and sorting them (or using a Max-Heap),
     a Min-Heap of size $K$ is more space-efficient.
     It keeps only the $K$ largest sums encountered so far.

     3. Direct Return: If the total number of levels is less than $k$, return -1.

    * */

    public long kthLargestLevelSum_Optimised(TreeNode root, int k) {
        if (root == null)
            return -1;

        // Use a Min-Heap to keep track of the top K largest sums
        PriorityQueue<Long> minHeap = new PriorityQueue<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int levelCount = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            long levelSum = 0;

            // Process all nodes at the current level
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                levelSum += node.data;

                if (node.left != null)
                    queue.offer(node.left);

                if (node.right != null)
                    queue.offer(node.right);
            }
            levelCount++;

            // Maintain only the K largest sums in the heap
            minHeap.offer(levelSum);
            if (minHeap.size() > k)
                minHeap.poll();
        }

        // If we have fewer levels than k, return -1
        if (levelCount < k)
            return -1;

        // The top of the min-heap is the kth largest sum
        if(!minHeap.isEmpty())
            return minHeap.peek();
        return -1;
    }

    // LeetCode 114. Flatten Binary Tree to Linked List

    /*
    Given the root of a binary tree, flatten the tree into a "linked list":

    The "linked list" should use the same TreeNode class
      where the right child pointer points to the next node in the list and
      the left child pointer is always null.

    The "linked list" should be in the same order as a pre-order traversal of the binary tree.
    * */

    public void flatten(TreeNode root) {

        if(root == null)
            return;

        TreeNode left = root.left;
        TreeNode right = root.right;

        root.left = null;

        flatten(left);
        flatten(right);

        root.right = left;

        TreeNode current = root;
        while(current.right != null)
            current = current.right;

        current.right = right;
    }

    public List<Queue<TreeNode>> createLevelLinkedList(TreeNode root){
        ArrayList<Queue<TreeNode>> result = new ArrayList<>();

        //visit the root
        Queue<TreeNode> current = new LinkedList<>();
        if(root != null)
            current.add(root);

        while(!current.isEmpty()){
            result.add(current);
            Queue<TreeNode> parents = current;
            current = new LinkedList<>();

            for(TreeNode parent: parents){

                //visit children
                if(parent.left != null)
                    current.add(parent.left);
                if(parent.right != null)
                    current.add(parent.right);
            }
        }
        return result;
    }

    //Optimized BFS (level order traversal using Deque)
    static void levelOrderTraversalBST(TreeNode root) {
        if (root == null) return;
        Deque<TreeNode> q = new ArrayDeque<>();
        q.addLast(root);
        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = q.removeFirst();
                System.out.println(node.data + " ");
                if (node.left != null) q.addLast(node.left);
                if (node.right != null) q.addLast(node.right);
            }
            System.out.println();
        }
    }

    //LeetCode 107. Binary Tree Level Order Traversal II
    /*
    Given the root of a binary tree, return the bottom-up level order traversal of its nodes' values.
    (i.e., from left to right, level by level from leaf to root).
    * */
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List result = new ArrayList();
        if (root == null) {
            return result;
        }
        Queue<TreeNode> queue = new LinkedList<TreeNode>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            ArrayList<Integer> level = new ArrayList();
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode head = queue.poll();
                level.add(head.data);
                if (head.left != null) {
                    queue.offer(head.left);
                }
                if (head.right != null) {
                    queue.offer(head.right);
                }
            }
            result.add(0, level);
        }
        return result;
    }

    // Find all ancestors of node in BST
    public static ArrayList<Integer> Ancestors(TreeNode root, int target) {
        ArrayList<Integer> ancestors = new ArrayList<>();
        findAncestors(root, target, ancestors);
        return ancestors;
    }

    static boolean findAncestors(TreeNode node, int target, ArrayList<Integer> ancestors) {
        if (node == null)
            return false;

        if (node.data == target)
            return true;

        if (findAncestors(node.left, target, ancestors) || findAncestors(node.right, target, ancestors)) {
            ancestors.add(node.data);
            return true;
        }

        return false;
    }

    //Find all descendants of given node in binary search tree

    public static ArrayList<Integer> findDescendants(TreeNode root, int target) {
        ArrayList<Integer> descendants = new ArrayList<>();

        // 1. Locate the target node in the BST
        TreeNode targetNode = findNode(root, target);

        // 2. If node exists, collect all nodes in its subtrees
        if (targetNode != null) {
            collectAllNodes(targetNode.left, descendants);
            collectAllNodes(targetNode.right, descendants);
        }

        return descendants;
    }

    // Helper to find the specific node using BST properties
    private static TreeNode findNode(TreeNode node, int target) {
        if (node == null || node.data == target) {
            return node;
        }

        if (target < node.data) {
            return findNode(node.left, target);
        } else {
            return findNode(node.right, target);
        }
    }

    // Helper to perform a traversal and add all child nodes to the list
    private static void collectAllNodes(TreeNode node, ArrayList<Integer> list) {
        if (node == null) {
            return;
        }

        // Using Pre-order traversal to collect
        list.add(node.data);
        collectAllNodes(node.left, list);
        collectAllNodes(node.right, list);
    }

    // efficient approach

    public static ArrayList<Integer> descendants(TreeNode root, int target) {
        ArrayList<Integer> result = new ArrayList<>();

        TreeNode targetNode = findNode(root, target);

        collect(targetNode.left, result);
        collect(targetNode.right, result);

        return result;
    }

    static void collect(TreeNode node, ArrayList<Integer> result) {
        if (node == null) return;

        result.add(node.data);
        collect(node.left, result);
        collect(node.right, result);
    }

    //LeetCode 1161. Maximum Level Sum of a Binary Tree
    /*
    Given the root of a binary tree, the level of its root is 1,
    the level of its children is 2, and so on.

    Return the smallest level x such that the sum of all the values
    of nodes at level x is maximal.

Example 1:

    Input: root = [1,7,0,7,-8,null,null]
Output: 2
Explanation:
Level 1 sum = 1.
Level 2 sum = 7 + 0 = 7.
Level 3 sum = 7 + -8 = -1.
So we return the level with the maximum sum which is level 2.

Example 2:

Input: root = [989,null,10250,98693,-89388,null,null,null,-32127]
Output: 2

    * */
    public int maxLevelSum(TreeNode root) {
        int maxSum = Integer.MIN_VALUE;
        int level = 0;
        int maxSumLevel = 0;

        Queue<TreeNode> bfs = new LinkedList<>();
        bfs.add(root);

        while(!bfs.isEmpty()){
            int size = bfs.size();
            int levelSum = 0;
            while(size-- > 0){
                TreeNode cur = bfs.poll();
                levelSum += cur.data;

                if(cur.left != null)
                    bfs.add(cur.left);

                if(cur.right != null)
                    bfs.add(cur.right);
            }
            level++;
            if(levelSum > maxSum){
                maxSum = levelSum;
                maxSumLevel = level;
            }
        }
        return maxSumLevel;
    }

    // LeetCode 543: Diameter of Binary Tree
    /*
    * The diameter of a binary tree is the length of the longest path between any two nodes in a tree.
    * This path may or may not pass through the root.
    * */
    public int diameterOfBinaryTree(TreeNode root) {
        Map<TreeNode, Integer> depthMap = new HashMap<>();
        Stack<TreeNode> visited = new Stack<>();
        int diameter = 0;

        if(root!=null)
            visited.push(root);

        while(!visited.isEmpty()){

            TreeNode node = visited.peek();

            if(node.left!=null && !depthMap.containsKey(node.left))
                visited.push(node.left);
            if(node.right!=null && !depthMap.containsKey(node.right))
                visited.push(node.right);

            visited.pop();
            int leftDepth = depthMap.getOrDefault(node.left, 0);
            int rightDepth = depthMap.getOrDefault(node.right, 0);

            depthMap.put(node, 1 + Math.max(leftDepth, rightDepth));
            diameter = Math.max(diameter, leftDepth + rightDepth);
        }
        return diameter;
    }

    //LeetCode 113. Path Sum II
    /*
    Given the root of a binary tree and an integer targetSum, return all root-to-leaf
    paths where the sum of the node values in the path equals targetSum.
    Each path should be returned as a list of the node values, not node references.
    * */
    public List<List<Integer>> pathSumII(TreeNode root, int targetSum) {
        List<List<Integer>> result = new ArrayList<>();
        pathSumII(root, targetSum, new ArrayList<>(), result);
        return result;
    }

    void pathSumII(TreeNode root, int sum, List<Integer> path, List<List<Integer>> result){
        if(root == null)
            return;
        path.add(root.data);
        if(root.left == null && root.right == null && root.data == sum)
            result.add(path);

        pathSumII(root.left, sum-root.data, new ArrayList<>(path), result);
        pathSumII(root.right, sum-root.data, new ArrayList<>(path), result);
    }

    //Optimized approach
    void pathSum(TreeNode root, int sum, List<Integer> path, List<List<Integer>> result){
        if(root == null)
            return;
        path.add(root.data);
        if(root.left == null && root.right == null && root.data == sum)
            result.add(new ArrayList<>(path));

        pathSum(root.left, sum-root.data, path, result);
        pathSum(root.right, sum-root.data, path, result);
        path.remove(path.size()-1);
    }

    // LeetCode 437. Path Sum III

    /*
    Given the root of a binary tree and an integer targetSum, return the number of paths
    where the sum of the values along the path equals targetSum.

    The path does not need to start or end at the root or a leaf, but it must go downwards
    (i.e., traveling only from parent nodes to child nodes).

    Input: root = [10,5,-3,3,2,null,11,3,-2,null,1], targetSum = 8
Output: 3
Explanation: The paths that sum to 8 are shown.
Example 2:

Input: root = [5,4,8,11,null,13,4,7,2,null,null,5,1], targetSum = 22
Output: 3
    */
    // Map for keeping track of (PrefixSum, timesPrefixSumSeen) during traversal
    Map<Long, Integer> hmap;
    int count;

    public int pathSum(TreeNode root, int targetSum) {
        hmap = new HashMap<>();
        count = 0;
        dfs(root, 0, targetSum);
        return count;
    }

    void dfs(TreeNode root, long prefixSum, int targetSum) {
        // base case
        if (root == null) return;


        prefixSum += root.data;

        // If map contains a sum equal to (prefixSum - targetSum), we need to increment count that many times
        if (hmap.containsKey(prefixSum-targetSum)) {
            count += hmap.get(prefixSum-targetSum);
        }

        // There can be cases when the prefixSum is directly equal to targetSum, we need to increment count
        if (targetSum == prefixSum) {
            count++;
        }

        // Update the prefixSum till current node and it's count
        hmap.put(prefixSum, hmap.getOrDefault(prefixSum, 0) + 1);

        // Recurse
        dfs(root.left, prefixSum, targetSum);
        dfs(root.right, prefixSum, targetSum);

        // Backtrack
        hmap.put(prefixSum, hmap.get(prefixSum) - 1);

    }

    /*
    LeetCode 112. Path Sum

    Given a binary tree and an integer target, check whether there is a root-to-leaf path with its sum as target.
    * */
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root == null)
            return false;
        else if(root.data == targetSum && isLeafNode(root))
            return true;
        else
            return hasPathSum(root.left, (targetSum - root.data)) ||
                    hasPathSum(root.right, (targetSum - root.data));
    }

    // LeetCode 653. Two Sum IV - Input is a BST

    /*
    Given the root of a binary search tree and an integer k;
    return true if there exist two elements in the BST such that
    their sum is equal to k, or false otherwise.

    Input: root = [5,3,6,2,4,null,7], k = 9
    Output: true

    Input: root = [5,3,6,2,4,null,7], k = 28
    Output: false
    * */

    public boolean findTargetTwoSum(TreeNode root, int keySum) {

        ArrayList<Integer> inorder = new ArrayList<>();
        inorder(root, inorder);

        int n = inorder.size();

        // 2 - Pointers
        int left = 0;
        int right = n-1;

        while(left < right){

            int sum = inorder.get(left) + inorder.get(right);

            if(sum == keySum)
                return true;

            else if(sum < keySum){
                left++;
            }

            else{
                right--;
            }
        }
        return false;
    }


    // Using HashSet and Queue
    public boolean findTarget_Optimised(TreeNode root, int k) {

        Set<Integer> set  = new HashSet<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()){
            TreeNode node =queue.poll();
            if (set.contains(k - node.data)) return true;
            set.add(node.data);
            if (node.left != null) queue.add(node.left);
            if (node.right != null) queue.add(node.right);
        }
        return false;
    }

    // Recursive approach
    Set<Integer> set = new HashSet<Integer>();

    public boolean findTargetRecursive(TreeNode root, int k) {

        if(root==null)
            return false;
           /*
check if the set contains the difference of current root value and target
if yes that means there exist two values whose sum is equal to target , so return true
        */

        if(set.contains(k-root.data))
            return true;
        // else it adds the value to the set

        set.add(root.data);
        // checks for the left and right nodes and returns ans

        return findTargetRecursive(root.left,k) || findTargetRecursive(root.right,k);
    }

    // Optimized O(N) time, O(H) space solution using in-order and reverse in-order
    public boolean findTargetSum(TreeNode root, int target) {
        if (root == null) return false;

        BSTIterator nextIterator = new BSTIterator(root, true);  // Forward in-order
        BSTIterator prevIterator = new BSTIterator(root, false); // Reverse in-order

        int left = nextIterator.next();
        int right = prevIterator.next();

        while (left < right) {
            int sum = left + right;
            if (sum == target)
                return true;
            if (sum < target)
                left = nextIterator.next();  // Move forward
            else right = prevIterator.next();  // Move backward
        }

        return false;
    }


    // LeetCode 103. Binary Search Tree Zigzag Level Order Traversal
    List<List<Integer>> zigZagLevelOrder(TreeNode root){

        List<List<Integer>> zigzag = new ArrayList<>();
        if(root == null)
            return zigzag;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        boolean flag = false;

        while(!queue.isEmpty()){

            int size = queue.size();
            List<Integer> level = new ArrayList<>();
            Stack<Integer> reverseStack = new Stack<>();

            for(int i=0; i<size; i++){

                TreeNode node = queue.poll();

                // check flag
                if(flag)
                    reverseStack.push(node.data);
                else
                    level.add(node.data);

                if(node.left != null)
                    queue.add(node.left);

                if(node.right != null)
                    queue.add(node.right);
            }
            flag = !flag;

            // Pop all elements from stack
            while(!reverseStack.isEmpty())
                level.add(reverseStack.pop());

            zigzag.add(level);
        }
        return zigzag;
    }

    //using Deque (more efficient approach)
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        if (root == null) return new ArrayList<List<Integer>>();
        List<List<Integer>> result = new ArrayList<>();
        // use ArrayDeque as a Queue
        Deque<TreeNode> q = new ArrayDeque<>();
        q.addLast(root);
        while (!q.isEmpty()) {
            int size = q.size();
            // use ArrayDeque as a Linked List
            Deque<Integer> ll = new ArrayDeque<>();
            for (int i = 0; i < size; i++) {
                TreeNode node = q.removeFirst();
                if (result.size() % 2 == 0)
                    ll.addLast(node.data);
                else
                    ll.addFirst(node.data);
                if (node.left != null)
                    q.addLast(node.left);
                if (node.right != null)
                    q.addLast(node.right);
            }
            result.add(new ArrayList<Integer>(ll));
        }
        return result;
    }

    //Duplicate Subtrees
    public List<TreeNode> printAllDups(TreeNode root) {
        ArrayList<TreeNode> list = new ArrayList<>();
        HashMap<String, Integer> map= new HashMap<>();
        helper(root,list,map);
        return list;
    }

    String helper(TreeNode root, ArrayList<TreeNode> list, HashMap<String,Integer> map){

        if(root==null)
            return "*";

        String data= root.data+" "+helper(root.left,list,map)+" "
                +helper(root.right,list,map);

        map.put(data, map.getOrDefault(data,0)+1);

        if(map.get(data)==2)
            list.add(root);

        return data;
    }

    // Function to find the vertical width of a Binary Tree.
    public int verticalWidth(TreeNode root) {
        // code here.
        HashMap<Integer,Integer> tm = new HashMap<>();
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        vertical(root,tm,0);

        for(int k : tm.keySet())
        {
            min = Math.min(min,k);
            max = Math.max(max,k);
        }

        if(min == Integer.MAX_VALUE && max == Integer.MIN_VALUE)
            return 0;
        if(min >= 0)
            return max+1;
        if(max <= 0)
            return (-1)*min+1;

        return max-min+1;
    }

    public void vertical(TreeNode root, HashMap<Integer,Integer> tm, int k)
    {
        if(root == null)
            return;
        tm.put(k,root.data);
        vertical(root.left,tm,k-1);
        vertical(root.right,tm,k+1);
    }

    /*
    // Function to find the vertical width of a Binary Tree.
    public int verticalWidth(Node root) {

        if(root == null)
            return 0;
        else if(root.left == null && root.right == null)//root = leaf
            return 1;
        else{

       // vertical width = 1 (for root node) + leftWidth + rightWidth

            return leftWidth(root) + rightWidth(root) + 1;
        }
    }

    // width of left subtree of root
    public int leftWidth(Node root){

        int width = 0;
        Node node = root;
        while(node.left!=null){
            node = node.left;
            width++;
        }
        return width;
    }

    // width of right subtree of root
    public int rightWidth(Node root){

        int width = 0;
        Node node = root;
        while(node.right!=null){
            node = node.right;
            width++;
        }
        return width;
    }
    */

    //Given a binary tree. Find the size of its largest subtree which is a Binary Search Tree.

    int bstSize;
    int largestBst(TreeNode root)
    {
        //if(checkBST(root)){
        if(isBst(root)){
            bstSize = 0;
            return getSize(root);
        }
        return Math.max(largestBst(root.left),largestBst(root.right));
    }

    int getSize(TreeNode root){
        if(root==null){
            return 0;
        }
        return 1+getSize(root.left)+getSize(root.right);
    }

    // Another approach to find if tree is valid BST
    boolean isBst(TreeNode root){
        if(root==null){
            return true;
        }
        if(root.left!=null && maxValue(root.left)>=root.data){
            return false;
        }
        if(root.right!=null && minValue(root.right)<=root.data){
            return false;
        }
        return isBst(root.left) && isBst(root.right);
    }

    //find max and min value if tree is not BST

    int maxValue(TreeNode root){
        int largest = Integer.MIN_VALUE;
        if(root.left!=null)
            largest = Math.max(largest, maxValue(root.left));

        largest = Math.max(largest, root.data);

        if(root.right!=null)
            largest = Math.max(largest, maxValue(root.right));
        return largest;
    }

    int minValue(TreeNode root){
        int smallest = Integer.MAX_VALUE;
        if(root.left!=null)
            smallest = Math.max(smallest, minValue(root.left));

        smallest = Math.min(smallest, root.data);

        if(root.right!=null)
            smallest = Math.min(smallest, minValue(root.right));
        return smallest;
    }

    // Merge 2 BST into 1 BST

    public List<Integer> merge(TreeNode root1, TreeNode root2) {
        List<Integer> merged = new ArrayList<>();
        List<Integer> list1 = inOrder(root1);
        List<Integer> list2 = inOrder(root2);
        mergeSortedLists(list1, list2, merged);
        return merged;
    }

    private List<Integer> inOrder(TreeNode root){
        List<Integer> inorder = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();
        TreeNode current = root;

        while(current != null || !stack.isEmpty()){
            while(current != null){
                stack.push(current);
                current = current.left;
            }
            current=stack.pop();
            inorder.add(current.data);
            current = current.right;
        }
        return inorder;
    }

    private void mergeSortedLists(List<Integer> list1, List<Integer> list2, List<Integer> result)
    {
        int i=0;
        int j=0;
        int m = list1.size();
        int n = list2.size();

        while(i<m && j<n){
            int x = list1.get(i);
            int y = list2.get(j);
            if(x <= y){
                result.add(x);
                i++;
            }else{
                result.add(y);
                j++;
            }
        }
        while(i<m){
            result.add(list1.get(i));
            i++;
        }
        while(j<n){
            result.add(list2.get(j));
            j++;
        }
    }

    //returns list containing the bottom view of the given tree.
    public ArrayList <Integer> bottomView(TreeNode root)
    {
        // Code here
        ArrayList<Integer> ans=new ArrayList<>();
        if(root==null)
            return ans;
        Queue<TreeNode> q=new LinkedList<>();
        Queue<Integer> wq=new LinkedList<>();
        q.add(root);
        wq.add(0);
        HashMap<Integer,Integer> mp=new HashMap<>();
        mp.put(0,root.data);
        while(!q.isEmpty()){
            TreeNode temp=q.remove();
            int tw=wq.remove();
            mp.put(tw,temp.data);
            if(temp.left!=null){
                q.add(temp.left);
                wq.add(tw-1);
            }
            if(temp.right!=null){
                q.add(temp.right);
                wq.add(tw+1);
            }
        }
        ArrayList<Integer> key=new ArrayList<>(mp.keySet());
        Collections.sort(key);
        for(int k:key)
            ans.add(mp.get(k));

        return ans;
    }

    /*

    Given a Binary Tree. Check for the Sum Tree for every node except the leaf node.
    Return true if it is a Sum Tree otherwise, return false.

    A SumTree is a Binary Tree where the value of a node is equal to the sum of
    the nodes present in its left subtree and right subtree.
    An empty tree is also a Sum Tree as the sum of an empty tree can be
    considered to be 0. A leaf node is also considered a Sum Tree.

    * */
    boolean isSumTree(TreeNode root) {

        if(root == null || (root.left == null && root.right == null))
            return true;

        int leftSum = findSum(root.left);
        int rightSum = findSum(root.right);

        if((leftSum + rightSum) == root.data){
            if(isSumTree(root.left) && isSumTree(root.right))
                return true;
        }
        return false;
    }

    int findSum(TreeNode root){
        if(root == null)
            return 0;
        return root.data + findSum(root.left) + findSum(root.right);
    }

    // LeetCode 545: Boundary Traversal of Binary Tree
    /*

Given a Binary Tree, find its Boundary Traversal. The traversal should be in the following order:

Left Boundary: This includes all the nodes on the path from the root to the leftmost leaf node.
You must prefer the left child over the right child when traversing.
Do not include leaf nodes in this section.

Leaf Nodes: All leaf nodes, in left-to-right order, that are not part of the left or right boundary.

Reverse Right Boundary: This includes all the nodes on the path from the rightmost leaf node to the root,
traversed in reverse order.
You must prefer the right child over the left child when traversing.
Do not include the root in this section if it was already included in the left boundary.

Note: If the root doesn't have a left subtree or right subtree, then the root itself is the left or right boundary.

Input: root[] = [1, 2, 3, 4, 5, 6, 7, N, N, 8, 9, N, N, N, N]
Output: [1, 2, 4, 8, 9, 6, 7, 3]

Input: root[] = [1, 2, N, 4, 9, 6, 5, N, 3, N, N, N, N 7, 8]
Output: [1, 2, 4, 6, 5, 7, 8]

Input: root[] = [1, N, 2, N, 3, N, 4, N, N]
Output: [1, 4, 3, 2]
Explanation:
Left boundary: [1] (as there is no left subtree)
Leaf nodes: [4]
Right boundary: [3, 2] (in reverse order)
Final traversal: [1, 4, 3, 2]
    * */
    ArrayList<Integer> boundaryTraversal(TreeNode root) {

        ArrayList<Integer> boundary = new ArrayList<>();

        /*
        if(isLeaf(root)){
            boundary.add(root.data);
            return boundary;
        }

        // step 1: Visit left boundary

        Node leftNode = root;
        while(leftNode.left.left != null){
            boundary.add(leftNode);
            leftNode = leftNode.left;
        }

        // step 2: Visit leaves
        // with pre-order traversal if leaf identified add it

        Node temp = root;
        */

        if (!isLeafNode(root))
            boundary.add(root.data);

        // Step 1: Add the left boundary
        addLeftBoundary(root.left, boundary);

        // Step 2: Add the leaf nodes
        addLeaves(root, boundary);

        // Step 3: Add the right boundary in reverse order
        addRightBoundary(root.right, boundary);

        return boundary;
    }

    // Add the left boundary (excluding leaf nodes)
    private void addLeftBoundary(TreeNode node, ArrayList<Integer> boundary) {
        while (node != null) {
            if (!isLeafNode(node))
                boundary.add(node.data);
            node = (node.left != null) ? node.left : node.right;
        }
    }

    // Add the leaf nodes using preorder traversal
    private void addLeaves(TreeNode node, ArrayList<Integer> boundary) {
        if (node == null)
            return;
        if (isLeafNode(node)) {
            boundary.add(node.data);
            return;
        }
        addLeaves(node.left, boundary);
        addLeaves(node.right, boundary);
    }

    // Add the right boundary in reverse (excluding leaf nodes)
    private void addRightBoundary(TreeNode node, ArrayList<Integer> boundary) {
        ArrayList<Integer> temp = new ArrayList<>();
        while (node != null) {
            if (!isLeafNode(node))
                temp.add(node.data);
            node = (node.right != null) ? node.right : node.left;
        }
        // Add in reverse order
        for (int i = temp.size() - 1; i >= 0; i--) {
            boundary.add(temp.get(i));
        }
    }

    // LeetCode 872. Leaf-Similar Trees for BST
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        List<Integer> leaf1 = new ArrayList<>();
        List<Integer> leaf2 = new ArrayList<>();

        getLeaves(root1, leaf1);
        getLeaves(root2, leaf2);

        return leaf1.equals(leaf2);
    }

    void getLeaves(TreeNode root, List<Integer> leaves) {
        if (root != null) {
            getLeaves(root.left, leaves);
            if (isLeafNode(root)) {
                leaves.add(root.data);
            }
            getLeaves(root.right, leaves);
        }
    }

    public int sumK(TreeNode root, int k) {

        // HashMap to store the frequency of prefix sums
        HashMap<Integer, Integer> prefixSumMap = new HashMap<>();

        // Initialize the prefix sum map with sum 0 (this allows paths that start from the root to be counted)
        prefixSumMap.put(0, 1);

        // Start DFS from the root with an initial sum of 0
        return countPaths(root, 0, k, prefixSumMap);
    }

    int countPaths(TreeNode root, int currentSum, int k, HashMap<Integer, Integer> prefixSumMap){
        if (root == null)
            return 0;

        // Update the current sum (prefix sum from root to current node)
        currentSum += root.data;

        // Check if there is a path that ends at the current node that sums to k
        int count = prefixSumMap.getOrDefault(currentSum - k, 0);

        // Update the prefix sum map: record the current prefix sum
        prefixSumMap.put(currentSum, prefixSumMap.getOrDefault(currentSum, 0) + 1);

        // Recurse down to the left and right children
        count += countPaths(root.left, currentSum, k, prefixSumMap);
        count += countPaths(root.right, currentSum, k, prefixSumMap);

        // After visiting both subtrees, decrement the current prefix sum count
        prefixSumMap.put(currentSum, prefixSumMap.get(currentSum) - 1);

        return count;
    }


    public List<Integer> inorder(TreeNode root){

        List<Integer> inorder = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();
        TreeNode current = root;

        while(current != null || !stack.isEmpty()){
            while(current != null){
                stack.push(current);
                current = current.left;
            }
            current=stack.pop();
            inorder.add(current.data);
            current = current.right;
        }
        return inorder;
    }

    //preorder
    public ArrayList<Integer> preorder(TreeNode root) {
        ArrayList<Integer> result = new ArrayList<>();
        if (root == null) return result;

        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            TreeNode current = stack.pop();
            result.add(current.data);

            // Push right first so left is processed first
            if (current.right != null) {
                stack.push(current.right);
            }
            if (current.left != null) {
                stack.push(current.left);
            }
        }
        return result;
    }

    // postorder : using 2 stacks
    public ArrayList<Integer> postorder(TreeNode root) {
        ArrayList<Integer> result = new ArrayList<>();
        if (root == null) return result;

        Stack<TreeNode> stack1 = new Stack<>();
        Stack<TreeNode> stack2 = new Stack<>();
        stack1.push(root);

        while (!stack1.isEmpty()) {
            TreeNode current = stack1.pop();
            stack2.push(current);

            if (current.left != null) stack1.push(current.left);
            if (current.right != null) stack1.push(current.right);
        }

        while (!stack2.isEmpty()) {
            result.add(stack2.pop().data);
        }

        return result;
    }

    // optimised - postorder : using only 1 stack
    public ArrayList<Integer> postorderTraverse(TreeNode root) {
        ArrayList<Integer> result = new ArrayList<>();
        if (root == null) return result;

        Stack<TreeNode> stack = new Stack<>();
        TreeNode current = root;
        TreeNode lastVisited = null;

        while (!stack.isEmpty() || current != null) {
            if (current != null) {
                stack.push(current);
                current = current.left;
            } else {
                TreeNode peekNode = stack.peek();
                if (peekNode.right != null && lastVisited != peekNode.right) {
                    current = peekNode.right;
                } else {
                    result.add(peekNode.data);
                    lastVisited = stack.pop();
                }
            }
        }

        return result;
    }


    //LeetCode 449. Serialize and Deserialize BST
    /*
    Serialization is converting a data structure or object into a sequence of bits so that
    it can be stored in a file or memory buffer, or transmitted across a network connection
    link to be reconstructed later in the same or another computer environment.

    Serialization is converting a data structure or object into a sequence of bits so that
    it can be stored in a file or memory buffer, or transmitted across a network connection
    link to be reconstructed later in the same or another computer environment.

Example 1:

Input: root = [2,1,3]
Output: [2,1,3]
    * */
    //Level Order Traversal
    public ArrayList<Integer> serialize(TreeNode root) {
        ArrayList<Integer> result = new ArrayList<>();
        if (root == null) return result;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();
            if (current == null) {
                result.add(null);
            } else {
                result.add(current.data);
                queue.add(current.left);
                queue.add(current.right);
            }
        }
        return result;
    }

    // Function to deserialize a list and construct the tree.
    public TreeNode deSerialize(ArrayList<Integer> arr) {
        if (arr.isEmpty())
            return null;

        Queue<TreeNode> queue = new LinkedList<>();
        TreeNode root = new TreeNode(arr.get(0));
        queue.add(root);
        int i = 1;

        while (!queue.isEmpty() && i < arr.size()) {
            TreeNode current = queue.poll();

            // Left child
            if (arr.get(i) != null) {
                current.left = new TreeNode(arr.get(i));
                queue.add(current.left);
            }
            i++;

            // Right child
            if (i < arr.size() && arr.get(i) != null) {
                current.right = new TreeNode(arr.get(i));
                queue.add(current.right);
            }
            i++;
        }
        return root;
    }

    // Encodes a tree to a single string.
    public String serializeBST(TreeNode root) {
        if(root == null)
            return "";

        // Simple Level Order Traversal

        Queue<TreeNode> q = new LinkedList();
        StringBuilder b = new StringBuilder();

        q.offer(root);
        while(!q.isEmpty()){
            TreeNode node = q.poll();

            // if node is null add any reference , which indicate node is null(i am using # for null representation)
            if(node == null){
                b.append("# ");

                // cant go null's left and right so skip that
                continue;
            }

				/* if we reach at this point means node is not null ,
				    add its val in stringBuilder and
					also add nodes' left and right into queue,
					for furthur all nodes's traversal	*/

            b.append(node.data+ " ");
            q.add(node.left);
            q.add(node.right);
        }

        // here entrie traversal is completed return the encoded string
        return b.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserializeBST(String data) {
        if (data == "")
            return null;

        Queue<TreeNode> q = new LinkedList<>();
        // Make values array by spliting the String on every " ".
        String[] values = data.split(" ");

        // It is pretty obvious Ist value in values is our root.
        TreeNode root = new TreeNode(Integer.parseInt( values[0] ));
        q.add(root);

		/*
		now traverse the String by checking its values,
		if val is not equal to # (means node was not null),
		make a new node of that value ,(say left)
		add that node into the left of cur node.
		for furthur travesal through whole string add left into queue.

		and then check next value if that is also not #
		make a new node of that value ,(say right)
		add that node into right of cur node.
		for furthur travesal through whole string add right into queue.


		*/
        for(int i=1; i< values.length; i++){

            TreeNode cur = q.poll();
            if(!values[i].equals("#")){
                TreeNode left = new TreeNode(Integer.parseInt( values[i] ));
                cur.left = left;
                q.add(left);
            }
            if(!values[++i].equals("#")){
                TreeNode right = new TreeNode(Integer.parseInt( values[i] ));
                cur.right = right;
                q.add(right);
            }
        }

        //  At this point we  deserialize the string into tree, return root of that tree
        return root;
    }

    static class BSTIterator {
        private Stack<TreeNode> stack = new Stack<>();
        private boolean forward; // true for in-order, false for reverse in-order

        public BSTIterator(TreeNode root, boolean forward) {
            this.forward = forward;
            pushAll(root);
        }

        public int next() {
            if (stack.isEmpty())
                return Integer.MAX_VALUE;
            TreeNode node = stack.pop();
            if (forward)
                pushAll(node.right);  // Move right in in-order
            else
                pushAll(node.left);  // Move left in reverse in-order
            return node.data;
        }

        private void pushAll(TreeNode node) {
            while (node != null) {
                stack.push(node);
                node = forward ? node.left : node.right;
            }
        }

        /*
        Fixing Two nodes of a BST

        Given the root of a Binary search tree(BST),
        where exactly two nodes were swapped by mistake.
        Your task is to fix (or correct) the BST by swapping them back.
         Do not change the structure of the tree.

Note: It is guaranteed that the given input will form BST,
 except for 2 nodes that will be wrong.
 All changes must be reflected in the original Binary search tree(BST).

        * */

        void correctBST(TreeNode root) {
            if (root == null) return;

            TreeNode first = null;
            TreeNode middle = null;
            TreeNode last = null;
            TreeNode prev = null;

            Stack<TreeNode> stack = new Stack<>();
            TreeNode curr = root;

            // Standard iterative inorder traversal
            while (!stack.isEmpty() || curr != null) {
                // 1. Go as far left as possible
                while (curr != null) {
                    stack.push(curr);
                    curr = curr.left;
                }

                // 2. Process the current node
                curr = stack.pop();

                // Detect a violation where the previous node is larger than the current
                if (prev != null && prev.data > curr.data) {
                    if (first == null) {
                        // First violation found
                        first = prev;
                        middle = curr;
                    } else {
                        // Second violation found
                        last = curr;
                    }
                }

                // Move the prev pointer to the node we just evaluated
                prev = curr;

                // 3. Move to the right child
                curr = curr.right;
            }

            // Fix the tree by swapping values back
            if (first != null && last != null) {
                // Case 1: The swapped nodes are not adjacent
                int temp = first.data;
                first.data = last.data;
                last.data = temp;
            } else if (first != null && middle != null) {
                // Case 2: The swapped nodes are right next to each other
                int temp = first.data;
                first.data = middle.data;
                middle.data = temp;
            }
        }
    }
}