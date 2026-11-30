package queues;

// linear data structure

// Terminology	    Meaning

// Front	    Position of the first element
// Rear	    Position of the last element
// Enqueue	    Insert an element
// Dequeue	    Remove the front element
// Peek / Front	    View the front element without removing it
// isEmpty()	    Check whether queue is empty
// isFull()	    Check whether a fixed-size queue is full
// Overflow	    Trying to insert into a full queue
// Underflow	Trying to remove from an empty queue
// Size	        Number of elements currently present

// Operation	Meaning

// addFirst()	Insert at front
// addLast()	Insert at rear
// removeFirst()	Remove from front
// removeLast()	Remove from rear
// peekFirst()	View front
// peekLast()	View rear


// types:
// 4.1 Simple Queue (Linear Queue)
// 4.2 Circular Queue
// 4.3 Deque (Double Ended Queue)
// 4.4 Priority Queue


// Queue Implementation from Scratch in Java

// There are three important approaches:
// 1. Queue using Array.
// 2. Queue using Linked List.
// 3. Queue using Circular Array.

public class Queue {

}
// 6.2 Important Java Queue methods

// Method	    Purpose	    Empty/full behaviour
// add(e)	    Insert	    Throws exception on failure
// offer(e)	    Insert	    Returns false on failure
// remove()	    Remove front	Throws exception if empty
// poll()	    Remove front	Returns null if empty
// element()	View front	    Throws exception if empty
// peek()	    View front	    Returns null if empty