package stackss;
// B. Stack implementation using Linked List
public class LLStack {

    static  class Node{
        int data;
        Node next;

        Node(int value){
            this.data = value;
            this.next = null;
        }
    }

    private Node top;

    public void push(int value){ //Insertion at beginning
        Node newNode = new Node(value);
        newNode.next = top; // present node goes to second position
        top = newNode; // and newNode is on top 
    }

    public int pop(){ //Deletion at beginning

        if(isEmpty()){
            System.out.println("Stack Underflow");
            return -1;
        }

        int poppedValue = top.data;

        top = top.next;
        return poppedValue; 
    }

    public int peek(){
        if(isEmpty()){
            System.out.println("Stack Underflow");
            return -1;
        }

        int peekValue = top.data;
        return peekValue;
    }


    public boolean isEmpty(){
        return top == null;
    }

    // public boolean isFull(){ Not required as LinkedLists have dynamic size
       
    // }
    public static void main(String[] args){
        LLStack stack  = new LLStack();
        System.out.println(stack.isEmpty());//true
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        System.out.println(stack.pop()); //40
        System.out.println(stack.pop()); //30
        stack.push(50);
        System.out.println(stack.peek());//50
        System.out.println(stack.isEmpty());//false
        
    }
}
