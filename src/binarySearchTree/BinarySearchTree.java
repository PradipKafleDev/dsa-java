package binarySearchTree;

import template.Node;

/**
 * Introduction to BST
 * 1. All nodes of left subtree are less than the root node
 * 2. All nodes of right subtree are more than the root node
 * 3. Both subtrees of each noe are also BST i. e they have the above two properties.
 */
public class BinarySearchTree {

    public static void main(String[] args) {
        Node n1 = new Node(8);
        Node n2 = new Node(3);
        Node n3 = new Node(10);
        Node n4 = new Node(1);
        Node n5 = new Node(6);
        Node n6 = new Node(14);
        Node n7 = new Node(4);
        Node n8 = new Node(7);

        n1.left = n2;
        n1.right = n3;
        n2.left = n4;
        n2.right = n5;
        n3.right = n6;
        n5.left = n7;
        n5.right = n8;

//        printInorder(n1);
//        System.out.println();
//        insertIntoBST(n1, 5);
//        printInorder(n1);

        printInorder(n1);
        System.out.println();
        n1 = deleteInABST(n1, 6);
        printInorder(n1);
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

}
