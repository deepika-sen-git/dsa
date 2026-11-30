public class ArrayCircularQ {

    int[] queue;
    int front;
    int rear;
    int size;

    ArrayCircularQ(int capacity) {
        queue = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    void enqueue(int value) {
        if (size == queue.length) {
            System.out.println("Queue overflow");
            return;
        }

        rear = (rear + 1) % queue.length;
        queue[rear] = value;
        size++;
    }

    int dequeue() {
        if (size == 0) {
            System.out.println("Queue Underflow");
            return -1;
        }
        int removed = queue[front];
        front = (front + 1) % queue.length;
        size--;

        if (size == 0) {
            front = 0;
            rear = -1;
        }
        return removed;
    }

    public int peek() {
        if (size == 0) {
            System.out.println("Queue is Empty");
            return -1;
        }

        return queue[front];
    }

    boolean isEmpty(){
        return size == 0;
    }
    boolean isFull(){
        return size == queue.length;
    }
    public void display() {
        if (size == 0) {
            System.out.println("Queue is Empty");
            return;
        }
        for(int i = 0; i<size; i++){
            System.out.print(queue [(front + i) % queue.length] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        ArrayCircularQ q = new ArrayCircularQ(10);
        q.display(); //Queue is Empty
        q.enqueue(0);
        q.enqueue(10);
        q.enqueue(20);
        q.display(); //  0 10 20

        System.out.println(q.dequeue()); // 0
        q.display(); // 10 20
        q.enqueue(30);
        // q.enqueue(30);
        // q.enqueue(30);
        q.display(); // 10 20 30
        System.out.println(q.dequeue()); // 10

        q.display(); // 20 30 
        System.out.println(q.peek()); // 20
    }
}
// Why maintain a separate size variable?

// Because front == rear alone cannot distinguish a full queue from a queue containing only one element in all circular queue designs.

// Maintaining size makes the conditions simple:
// - Empty: size == 0
// - Full: size == capacity