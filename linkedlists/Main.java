// Create a Node class
class Node{
    int data;
    Node next; //next node

    Node(int data){
        this.data = data;
        this.next = null;
    }
}

// class Node: Defines the structure of one node.
// int data: Stores the node's value.
// Node next: Stores a reference to another Node.
// Node(int data): Constructor.
// this.data = data: Assigns the supplied value.
// this.next = null: Initially, the node isn't connected to another node.

public class Main{
    public static void main(String[] args){
        // Create a single node
        Node first = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30); 	// Create a linked list of N nodes

        first.next = second; // Important: first.next = second doesn't copy the second node. It stores a reference to that object.
        second.next = third;
        // third.next = null; // already null

        Node head = first;

        // Traversal 
        // Traverse and print linked list
        Node temp = head;
        int count = 0;
        while(temp != null){
            System.out.println(temp.data);
            count++;
            temp = temp.next;
        }
        System.out.println("Total Nodes Count is " + count);

       
    }
}


// Remember this pattern:
// Node temp = head;

// while (temp != null) {
//     // Process current node
//     temp = temp.next;
// }


// This is the foundation of almost every Linked List algorithm.