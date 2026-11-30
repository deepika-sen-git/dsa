public class LLQueue {

    class Node{

        Node next;
        int data;
    
        Node(int value){
            this.data = value;
            this.next = null;
        }
    }

    Node front = null;
    Node rear = null;

    void enqueue(int value){
        Node newNode = new Node(value);

        if(rear == null){ //empty queue
        front = rear = newNode;
           return;
        }

        rear.next = newNode;
        rear = newNode;
    }

    int dequeue(){
        if(front == null){ // queue empty
            System.out.println("Queue Underflow");
            return -1;
        }
        int removed = front.data;
        front = front.next;

        if(front == null){
            rear = null;
        }
        return removed;
    }
    int peek(){
        if(front == null) return -1;
        return front.data;
    }

    boolean isEmpty(){
        return front == null;
    }
    public void display(){
        if(isEmpty()) System.out.println("Queue is Empty");

        Node current = front;

        while(current != null){
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }
     
    public static void main(String[] args){
        LLQueue q = new LLQueue();
        q.display(); //Queue is Empty
        q.enqueue(0);
        q.enqueue(10);
        q.enqueue(20);
        q.display(); //  0 10 20

        System.out.println(q.dequeue()); // 0
        q.display(); // 10 20
        q.enqueue(30);
        q.display(); // 10 20 30
        System.out.println(q.dequeue()); // 10

        q.display(); // 20 30 
        System.out.println(q.peek()); // 20
    }
}
// Important interview question: Why do we need both front and rear?

// Because:
// - Without rear, insertion at the end requires traversing the entire linked list: O(n).
// - With rear, insertion becomes O(1).