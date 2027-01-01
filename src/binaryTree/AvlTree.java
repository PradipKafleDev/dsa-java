package binaryTree;

/**
 * AVL tree is a self-balancing BST in which for every node, the heights of the left and right subtrees
 * differ by at most 1.
 * Balance factor (BF) = h(l) - h(r)
 * Note: For every node, this must be -1, 0, or 1. if an insertion or deletion makes it anything else, the
 * tree fixes itself using rotation.
 * <p>
 * Rule: if height balance is 0 then it means it is balanced.
 * if its "-" that means the RHS is too heavy and if its "+" then the LHS is too heavy
 * <p>
 * Rotation
 * 1. LL (if hb(x) > 1 and key < x.left.data)
 * 2. RR (if hb(x) < -1 and key > x.right.data)
 * 3. LR (if hb(x) > 1 and key > x.left data)
 * 4. RL (if hb(x) < -1 and key < x.right.data)
 *
 */
public class AvlTree {

    public static void main(String[] args) {

    }

    /* Get the node height */
    static int height(Node node) {
        // A null node has height -1, and a leaf has height 0
        return node == null ? -1 : node.height;
    }

    /* Update the node height */
    static void updateHeight(Node node) {
        // Node height is the height of the taller subtree plus 1
        node.height = Math.max(height(node.left), height(node.right)) + 1;
    }

    static Node leftRotate(Node node) {
        Node child = node.right;
        Node grandChild = child.left;
        // Rotate node to the left around child
        child.left = node;
        node.right = grandChild;
        // Update the node height
        updateHeight(node);
        updateHeight(child);
        // Return the root of the rotated subtree
        return child;
    }

    static Node rightRotate(Node node) {
        Node child = node.left;
        Node grandChild = child.right;
        // Rotate node to the right around child
        child.right = node;
        node.left = grandChild;
        // Update the node height
        updateHeight(node);
        updateHeight(child);
        // Return the root of the rotated subtree
        return child;
    }

    static class Node {
        int data, height;
        Node left, right;

        public Node(int data) {
            this.data = data;
        }
    }

}
