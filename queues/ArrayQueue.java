class ArrayQueue {
    int[] queue;
    int front;
    int rear;
    
    ArrayQueue(int capacity){
        queue = new int[capacity];
        front = -1;
        rear = -1;
    }

    void enqueue(int element){
        if(rear == queue.length - 1){
            System.out.println("Queue Overflow");
            return;
        }
        if (front==-1) {
            front = 0;
        }
        rear++;
        queue[rear] = element;
    }

    public int dequeue(){
        if(front == -1){
            System.out.println("Queue Underflow");
            return -1;
        }
        int dequeuedEle = queue[front];
        if(rear == front){
            rear = front = -1;
        }
        else{
            front++;
        }
        return dequeuedEle;
    }

    public void display(){
        if(isEmpty()){
            System.out.println("Queue is Empty");
            return;
        }

        for(int i=front; i<=rear; i++){
            System.out.print(queue[i] + " ");
        }
        System.out.println();
    }
    boolean isEmpty(){
        return front == -1;
    }

    int peek(){
        if(front == -1) return -1;
        return queue[front];
    }

    public static void main(String[] args){
        ArrayQueue q = new ArrayQueue(10);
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
// Note: This is a basic linear queue. It intentionally does not reuse spaces created by dequeue; that is what our circular implementation will solve.