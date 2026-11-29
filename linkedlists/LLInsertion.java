class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

// Terminology	    Meaning
// Node 	Individual element of a Linked List
// Data	    Value stored inside a node
// Next 	Reference to the next node
// Head	    Reference to the first node
// Tail 	Reference to the last node
// Null     Indicates no next node/reference
// Pointer	    General term for a reference to another node
// Traversal	    Visiting nodes one by one
// Insertion	    Adding a new node
// Deletion	    Removing a node
// Predecessor	    Previous node
// Successor	    Next node
// Current	    Node currently being processed
// Temporary (temp)	    Reference used for traversal or intermediate operations
// Length/Size	    Total number of nodes
// Cycle/Loop	    A node links back to an earlier node

public class LLInsertion {

    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);

        Node head = a;

        a.next = b;

        // Insert at beginning
        Node to_insert_at_beginning = new Node(0);
        to_insert_at_beginning.next = head;
        head = to_insert_at_beginning;

        Node temp = head;

        while (temp != null) {
            // System.out.println(temp.data);
            temp = temp.next;
        }

        // Insert at end
        Node to_insert_at_end = new Node(40);
        temp = head;
        while (temp.next != null) {
            // System.out.println(temp.data);
            temp = temp.next;
        }
        temp.next = to_insert_at_end;
        // System.out.println(temp.data);
        // System.out.println(temp.next.data);


        // Insert at given position
        Node to_insert_at_position = new Node(50);
        int position = 2;
        int i = 0;
        temp = head;
        while (i < position) {
            System.out.println(temp.data);
            temp = temp.next;
            i++; //0, 1, 2(0, 10, 20, 40)
        }
        to_insert_at_position.next = temp.next;
        temp.next = to_insert_at_position;

        temp = head;
        while (temp.next != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

}
