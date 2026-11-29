package stackss;

public class PushAtBottom {

    static class Node {
        int data;
        Node next;

        Node(int value) {
            this.data = value;
            this.next = null;
        }
    }

    private Node top;

    public void push(int value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
    }

    public void pushAtBottom(int value) {
        Node newNode = new Node(value);
        if (top == null) {
            // top = newNode;
            push(value);
            return;
        }
        Node temp = top;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;

    }

    public int pop() {
        if (top == null) {
            return -1;
        }
        int poppedValue = top.data;
        top = top.next;
        return poppedValue;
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

    public void pushAtBottomRecursive(int value) {
        // Node newNode = new Node(value);
        if (top == null) {
            // top = newNode;
            push(value);
            return;
        }
        int temp = pop();
        pushAtBottomRecursive(value);
        push(temp);
    }

    public static void main(String[] args) {
        PushAtBottom stack = new PushAtBottom();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.display();
        // 30
        // 20
        // 10
        stack.pushAtBottom(0);
        stack.display();
        // 30
        // 20
        // 10
        // 0
        stack.pushAtBottomRecursive(-1);
        stack.display();
        // 30
        // 20
        // 10
        // 0
        // -1
    }
}
