package stackss;

// B. Stack implementation using Linked List
public class LLStack {

    static class Node {
        int data;
        Node next;

        Node(int value) {
            this.data = value;
            this.next = null;
        }
    }

    private Node top;

    public void push(int value) { // Insertion at beginning
        Node newNode = new Node(value);
        newNode.next = top; // present node goes to second position
        top = newNode; // and newNode is on top
    }

    public int pop() { // Deletion at beginning

        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }

        int poppedValue = top.data;

        top = top.next;
        return poppedValue;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }

        int peekValue = top.data;
        return peekValue;
    }

    public boolean isEmpty() {
        return top == null;
    }

    // public boolean isFull(){ Not required as LinkedLists have dynamic size

    // }

    public void reverseStack() {
        if (top == null) {
            return;
        }
        int temp = pop();
        reverseStack();
        pushAtBottomRecursive(temp);
    }

    public void pushAtBottomRecursive(int value) {
        if (top == null) {
            push(value);
            return;
        }
        int temp = pop();
        pushAtBottomRecursive(value);
        push(temp);
    }

    public void sortStack(){
        if (top == null) {
            return;
        }
        int temp = pop();
        sortStack();
        sortedInsert(temp);
    }

    public void sortedInsert(int value){
        if(isEmpty()){
            push(value);
            return;
        }

        if(value <= top.data){
            push(value);
        }
        else{
            int temp = pop();
           sortedInsert(value);
           push(temp);
        }
    }

    public void display() {

        if (top == null) {
            System.out.println("No elements present");
            return;
        }
        Node temp = top;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        LLStack stack = new LLStack();
        // System.out.println(stack.isEmpty());//true
        stack.push(80);
        stack.push(10);
        stack.push(20);
        stack.push(60);
        stack.push(40);
        // System.out.println(stack.pop()); //40
        // System.out.println(stack.pop()); //30
        stack.push(50);
        // System.out.println(stack.peek());//50
        // System.out.println(stack.isEmpty());//false

        // stack.display();
        // // 50
        // // 40
        // // 30
        // // 20
        // // 10
        // stack.reverseStack();
        // stack.display();
        // // 10
        // // 20
        // // 30
        // // 40
        // // 50

        // stack.display();
        // 50
        // 40
        // 30
        // 20
        // 10
        stack.sortStack();
        stack.display();
        // 10
        // 20
        // 30
        // 40
        // 50
    }
}
