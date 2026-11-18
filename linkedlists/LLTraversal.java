 // Search an element

 class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
 }

 public class LLTraversal{
    public static void main(String[] args){
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);
        Node f = new Node(60);
        Node g = new Node(70);
        Node h = new Node(80);
        Node k = new Node(90);

        int searchEle = 30;

        Node head = a;
        Node tail = d;

        Node temp = head;
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        f.next = g;
        g.next = h;
        h.next = k;
        
        while(temp.next != null){
            // System.out.println(temp.data);
            if(temp.data == searchEle){
                System.out.println("Element found");
                break;
            }
            temp = temp.next;
        }

        // Find the last node
        while(temp.next != null){
            if(temp.next.next == null){
                System.out.println("Last Node data " + temp.next.data);
                break;
            }
            temp = temp.next;
        }

        // Find the middle node

        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next!= null){
            slow = slow.next;
            fast = fast.next.next;
        }
        System.out.println("Middle Node data " + slow.data);

        // Find the Nth node
        int findIndex = 5;
        int i = 0;
        Node tp = head;
        while(i < findIndex){
            i++;
            tp = tp.next;
        }
        System.out.println("Data at " + findIndex + " index is " + tp.data);

        // Find the Nth node from the end

        int findIndexFromEnd = 4;
        Node faster = head;
        for(int j =0; j< findIndexFromEnd; j++){

               if (faster == null) {
                break; // n is greater than the number of nodes
            }
            faster = faster.next;
        }
        Node slower = head;
        while(faster != null){
           slower = slower.next;
           faster = faster.next;
        }
        System.out.println("Data at " + findIndexFromEnd + " index from end is " + slow.data);
    }
 }