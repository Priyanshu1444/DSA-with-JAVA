public class ReverseLL {
    // Node structure
    public static class Node {
        int data;
        public Node next;
        
        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Class properties
    public Node head;
    public Node tail; // Added tail tracking variable

    // Helper to add at the beginning
    public void addFirst(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    // Helper to print the list
    public void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // YOUR REVERSE METHOD MOVED HERE SO IT CAN ACCESS 'head' AND 'tail'
    public void reverse() {
        Node prev = null;
        Node curr = tail = head; // tail points to current head before reverse loop
        Node next;

        while(curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    // Main method to run the execution
    public static void main(String[] args) {
        ReverseLL ll = new ReverseLL();
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addFirst(4);
        ll.addFirst(5);
        ll.addFirst(3);

        System.out.print("Original List: ");
        ll.print();

        ll.reverse();
        
        System.out.print("Reversed List: ");
        ll.print();       
    }
}
