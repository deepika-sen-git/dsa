package trees;
class Node{
        int data;
        Node left;
        Node right;

        Node(int value){
            this.data = value;
            this.left = null;
            this.right = null;
        }
         public void printRootData(Node root){
        if(root == null){
            return ;
        }
        System.out.println(root.data);
    }

    }
public class Main {

       public static void main(String[] args) {
        Node root = new Node(101);
        root.left = new Node(20);
        root.right = new Node(30);

        root.left.left = new Node(40);
        root.left.right = new Node(50);

        root.right.left = new Node(6);
        root.right.right = new Node(77);

        root.printRootData(root); //101 This only prints the root. To print every node, we need Tree Traversal.
    }
}
