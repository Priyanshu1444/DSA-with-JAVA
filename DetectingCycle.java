public class DetectingCycle {
    // Node structure
    public static class Node {
        int data;
        public Node next;
        
        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Instance variable for the head of the list
    public Node head;

    // YOUR CYCLE DETECTION METHOD
    public boolean isCycle() {    // Floyd's cycle finding algo
        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null) {
            slow = slow.next;        // +1 step
            fast = fast.next.next;   // +2 steps
            if(slow == fast) {
                return true; // cycle exists
            }
        }

        return false; // cycle does not exist
    }

    

    public static void main(String[] args) {
        // Create an object to access non-static members
        DetectingCycle list = new DetectingCycle();

        // Creating a cyclic linked list: 1 -> 2 -> 3 -> (points back to 1)
        list.head = new Node(1);
        list.head.next = new Node(2);
        list.head.next.next = new Node(3);
        list.head.next.next.next = list.head; // Creates the cycle

        // Check and print the result
        System.out.println("Does cycle exist? " + list.isCycle());
    }
}
