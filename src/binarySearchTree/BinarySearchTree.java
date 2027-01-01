package binarySearchTree;

import template.Node;

import java.util.ArrayDeque;

/**
 * Introduction to BST
 * 1. All nodes of left subtree are less than the root node
 * 2. All nodes of right subtree are more than the root node
 * 3. Both subtrees of each noe are also BST i. e they have the above two properties.
 */
public class BinarySearchTree {

    public static void main(String[] args) {
//        Node n1 = new Node(8);
//        Node n2 = new Node(3);
//        Node n3 = new Node(10);
//        Node n4 = new Node(1);
//        Node n5 = new Node(6);
//        Node n6 = new Node(14);
//        Node n7 = new Node(4);
//        Node n8 = new Node(7);
//
//        n1.left = n2;
//        n1.right = n3;
//        n2.left = n4;
//        n2.right = n5;
//        n3.right = n6;
//        n5.left = n7;
//        n5.right = n8;

//        printInorder(n1);
//        System.out.println();
//        insertIntoBST(n1, 5);
//        printInorder(n1);

//        printInorder(n1);
//        System.out.println();
//        n1 = deleteInABST(n1, 6);
//        printInorder(n1);

        Node root = new Node(15);
        Node n1 = new Node(10);
        Node n2 = new Node(20);
        Node n3 = new Node(8);
        Node n4 = new Node(12);
        Node n5 = new Node(16);
        Node n6 = new Node(25);
        Node n7 = new Node(11);
        Node n8 = new Node(13);
        Node n9 = new Node(24);
        Node n10 = new Node(14);

        root.left = n1;
        root.right = n2;
        n1.left = n3;
        n1.right = n4;
        n4.left = n7;
        n4.right = n8;
        n8.right = n10;
        n2.left = n5;
        n2.right = n6;
        n6.left = n9;

//        int[] arr = {1, 3, 4, 5, 6, 8, 9};
//        Node arrToTree = convertSortedArrayIntoBalancedBST(arr, 0, arr.length - 1);
//        printInorderIterative(arrToTree);

        int[] arr = {8, 5, 1, 7, 10, 12};
        Node arrToTree = convertBSTFromGivePreOrderTraversal(arr, 0, arr.length - 1);
        printInorderIterative(arrToTree);

//        printInorder(root);

//        Node inorderPredecessor = inOrderPredecessor(root, 10, null);
//        if (inorderPredecessor == null) {
//            System.out.println("Predecessor is null");
//        } else {
//            System.out.println(inorderPredecessor.data);
//        }
    }

    static void printInorder(Node root) {
        if (root == null) return;
        printInorder(root.left);
        System.out.print(root.data + " --> ");
        printInorder(root.right);
    }

    static boolean search(Node root, int key) {
        if (root == null) return false;
        if (root.data == key) return true;
        if (key > root.data) {
            return search(root.right, key);
        } else {
            return search(root.left, key);
        }
    }

    // NOTE: We always insert at Leaf Node.
    static Node insertIntoBST(Node root, int data) {
        if (root == null) {
            return new Node(data);
        }
        if (root.data > data) {
            root.left = insertIntoBST(root.left, data);
        }
        if (root.data < data) {
            root.right = insertIntoBST(root.right, data);
        }
        return root;
    }

    /**
     * Delete in a BST
     * Case1: In the first case, the node to be deleted is the leaf node. In such case
     * simply delete the node from the tree.
     * Case2: In the second case, the node to be deleted lies has a single child node. In
     * such case follow the step below:
     * 1. Replace that node with its child node
     * 2. Remove the child node from its original position.
     * Case3: In the third case, the node to be deleted has two children. In such case
     * follow the steps below
     * 1. Get the inorder successor of that node
     * 2. Replace the node with the inorder successor
     * 3. Remove the inorder successor from its original position.
     */
    static Node deleteInABST(Node root, int key) {
        if (root == null) return null;
        if (root.data > key) {
            root.left = deleteInABST(root.left, key);
        } else if (root.data < key) {
            root.right = deleteInABST(root.right, key);
        } else {
            if (root.left == null) {
                return root.right;
            }
            if (root.right == null) {
                return root.left;
            }
            Node inorderSuccessor = findSmallest(root.right);
            root.data = inorderSuccessor.data;
            root.right = deleteInABST(root.right, inorderSuccessor.data);
        }

        return root;
    }

    // In a BST the smallest element will be all the way to the left side.
    static Node findSmallest(Node root) {
        Node temp = root;
        while (temp.left != null) {
            temp = temp.left;
        }
        return temp;
    }

    // Note: We can also do a pre-order traversal and check if the array is sorted then its valid BST
    // A tree is valid BST if the data are sorted
    static boolean checkIfTreeIsBST(Node root) {
        return validateBst(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    static boolean validateBst(Node root, int min, int max) {
        if (root == null) return true;
        if (root.data <= min || root.data >= max) {
            return false;
        }
        return validateBst(root.getLeft(), min, root.data)
                && validateBst(root.getRight(), root.data, max);

    }

    /**
     * If left present: Find the largest on left
     * else find which node sent this node to right.
     */
    static Node inOrderPredecessor(Node root, int key, Node predecessor) {
        if (root == null) return null;

        if (root.data > key) {  // traversing to the left
            return inOrderPredecessor(root.left, key, predecessor);
        } else if (root.data < key) { // traversing to right
            predecessor = root;
            return inOrderPredecessor(root.right, key, predecessor);
        } else {
            if (root.left == null) {
                return predecessor;
            } else {
                return findLargest(root.left);
            }
        }
    }
    // 8, 10, 12, 15, 16, 20, 25

    static Node findLargest(Node root) {
        while (root.getRight() != null) {
            root = root.getRight();
        }
        return root;
    }

    /**
     * Iterative Inorder Traversal
     * step 1: Go to the left until find null and push into the stack
     * step 2: When curr == null, pop from stack and make curr = pop.right
     */
    static void printInorderIterative(Node root) {
        if (root == null) return;
        ArrayDeque<Node> stack = new ArrayDeque<>();
        Node curr = root;

        while (!stack.isEmpty() || curr != null) {
            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }

            Node popped = stack.pop();
            System.out.print(popped.data + " --> ");
            curr = popped.right;
        }
    }


    static void printPreOrderIterative(Node root){
        if(root == null) return;
        ArrayDeque<Node> stack = new ArrayDeque<>();
        Node curr = root;

        while (!stack.isEmpty() || curr != null){
            while (curr != null){
                System.out.print(curr.data + " --> ");
                stack.push(curr);
                curr = curr.left;
            }
            Node popped = stack.pop();
            curr = popped.right;
        }

    }

    static Node convertSortedArrayIntoBalancedBST(int[] arr, int l, int r) {
        if (l > r) return null;
        int m = (l + r) / 2;
        Node root = new Node(arr[m]);
        root.left = convertSortedArrayIntoBalancedBST(arr, l, m - 1);
        root.right = convertSortedArrayIntoBalancedBST(arr, m + 1, r);
        return root;
    }

    static Node convertBSTFromGivePreOrderTraversal(int[] arr, int left, int right) {
        if (left > right) return null;
        Node root = new Node(arr[left]);
        int i = left + 1;
        for(; i <= right; i++){
            if(arr[i] > arr[left]) break;
        }
        root.left = convertBSTFromGivePreOrderTraversal(arr, left + 1, i -1);
        root.right = convertBSTFromGivePreOrderTraversal(arr, i, right);
        return root;
    }

}
