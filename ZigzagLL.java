public class ZigzagLL {

    // Definition for a Singly Linked List Node
    static class Node {
        int data;
        Node next;
        
        Node(int d) {
            this.data = d;
            this.next = null;
        }
    }

    // Custom LinkedList Class containing the core operations
    static class LinkedList {
        Node head;
        Node tail;

        // Helper to append nodes sequentially
        public void addLast(int data) {
            Node newNode = new Node(data);
            if (head == null) {
                head = tail = newNode;
                return;
            }
            tail.next = newNode;
            tail = newNode;
        }

        // Core Zigzag Reordering Algorithm
        public void zigzag() {
            // Base case: If list is empty or has only 1 element, no reordering needed
            if (head == null || head.next == null) {
                return;
            }

            // 1. Find the middle of the linked list (Tortoise and Hare approach)
            Node slow = head;
            Node fast = head.next;
            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
            }
            Node mid = slow;

            // 2. Reverse the second half of the linked list
            Node curr = mid.next;
            mid.next = null; // Split the list into two disconnected halves
            Node prev = null;
            Node nextNode;

            while (curr != null) {
                nextNode = curr.next;
                curr.next = prev;
                prev = curr;
                curr = nextNode;
            }

            // 3. Alternate merge (Zig-zag merge)
            Node left = head;
            Node right = prev; // 'prev' is now the head of the reversed second half
            Node nextL, nextR;

            // FIXED: Evaluates pointers 'left' and 'right' to handle both odd and even lists safely
            while (left != null && right != null) {
                nextL = left.next;
                left.next = right;
                nextR = right.next;
                right.next = nextL;

                // Advance iteration tracking references forward
                left = nextL;
                right = nextR;
            }
        }

        // Helper to print the current state of the linked list
        public void print() {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + " -> ");
                temp = temp.next;
            }
            System.out.println("null");
        }
    }

    // Execution Runner
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.addLast(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(4);
        ll.addLast(5);
        ll.addLast(6);
        
        System.out.print("Original List: ");
        ll.print(); 
        
        ll.zigzag(); 
        
        System.out.print("Zigzag List:   ");
        ll.print(); 
    }
}
