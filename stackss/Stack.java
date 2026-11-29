package stackss;

public class Stack {
     private int[] arr;
        private int top;
        private int capacity;

        Stack(int size){
            arr = new int[size];
            capacity = size;
            top = -1;
        }

        //Insert an element
    public void push(int data){
        if(top == capacity -1){
            System.out.println("StackOverFlowError");
            return;
        }
        top++;
        arr[top] = data;
        }


        // Delete element
    public int pop(){
        if(top == -1){
            System.out.println("StackUnderFlowError");
            return -1;

        }
        return arr[top--];
    }

// Return top element
public int peek(){
     if(top == -1){
            System.out.println("StackUnderFlowError");
            return -1;
        }
        return arr[top];
}

//Check if empty
public boolean isEmpty(){
    return top == -1;
}

// Check if full
public boolean isFull(){
    return top == capacity-1;
}

//display all elements
public void display(){
    for(int i=top; i>=0; i--){
        System.out.println(arr[i]);
    }
}


    public static void main(String[] args){
       Stack stack = new Stack(5);
       stack.push(31);
       stack.push(42);
       stack.display();
//        42
// 31
       stack.pop();
       stack.display();
    //    31
        stack.push(52);
        stack.push(63);
        stack.peek();
        stack.display();
//         63
// 52
// 31
        stack.pop();
        stack.pop();
        stack.display();
        // 31
        stack.push(64);
        stack.push(65);
        stack.push(66);
        stack.push(67);
        stack.display();
//         67
// 66
// 65
// 64
// 31
    }
}


// linear data structure
// LIFO — Last In, First Out.

// Terminology	    Meaning
// Stack	    Linear data structure following LIFO
// TOP	    Position of the most recently inserted element
// Push	    Insert an element O(1)
// Pop	    Remove the top element O(1)
// Peek/Top	    View the top element without removing it O(1)   
// isEmpty	    Check whether the stack is empty O(1)
// isFull	    Check whether a fixed-size stack is full O(1)
// Overflow	    Trying to insert into a full fixed-size stack
// Underflow	Trying to remove an element from an empty stack
// LIFO	        Last In, First Out
// Call Stack	Stack used to manage method execution
// Stack Frame	Information associated with a method call

// There are two fundamental ways to implement a Stack.
// 1. Using an Array.
// 2. Using a Linked List.


// to Run : javac stacks/Stack.java java stacks.Stack