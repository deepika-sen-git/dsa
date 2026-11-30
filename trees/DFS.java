package trees;
// DFS explores a branch deeply before moving to another branch.

// There are three main DFS traversals.
// 1. Preorder Traversal (Root → Left → Right)
// 1. Inorder Traversal (Left → Root →  Right)
// 1. Postorder Traversal (Left → Right → Root)

class Node {
    int data;
    Node left;
    Node right;

    Node(int value) {
        this.data = value;
        this.left = null;
        this.right = null;
    }

}

public class DFS {
    static void preorder(Node root) {
        if (root == null) {
            return;
        }
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);

    }

    static void inorder(Node root) {
        if (root == null) {
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);

    }

    static void postorder(Node root) {
        if (root == null) {
            return;
        }
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");

    }

    public static void main(String[] args) {
        Node root = new Node(101);
        root.left = new Node(20);
        root.right = new Node(30);

        root.left.left = new Node(40);
        root.left.right = new Node(50);

        root.right.left = new Node(6);
        root.right.right = new Node(77);

        preorder(root); // 101 20 40 50 30 6 77
        System.out.println();
        inorder(root); // 40 20 50 101 6 30 77
        System.out.println();
        postorder(root); // 40 50 20 6 77 30 101
    }
}
