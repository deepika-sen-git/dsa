import java.util.Stack;

public class Main {

    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println(stack);

        System.out.println(stack.peek());

        System.out.println(stack.pop());

        System.out.println(stack.isEmpty());

        System.out.println(stack.size());

        // [10, 20, 30]
        // 30
        // 30
        // false
        // 2
    }
}
// Important: Stack vs Deque
// Although Java provides Stack, the recommended modern approach is generally to
// use Deque with ArrayDeque when you need a stack.

// Why?
// - Stack is a legacy class.
// - It extends Vector, which has synchronized methods.
// - ArrayDeque is generally more efficient for ordinary single-threaded stack
// operations.