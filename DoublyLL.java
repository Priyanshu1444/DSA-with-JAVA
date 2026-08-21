public class DoublyLL {
    
    // Node class made static so it can be cleanly constructed
    public static class Node {
        int data;
        Node next;
        Node prev;

        public Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }
    
    // FIXED: Removed static keyword so multiple list instances can coexist safely
    public Node head;
    public Node tail;
    public int size;

    // Add node to the front of the list
    public void addFirst(int data) {
        Node newNode = new Node(data);
        size++; // FIXED: Increment size tracking upon adding elements
        
        if (head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    // Print the entire doubly linked list
    public void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Remove node from the front of the list
    public int removeFirst() {
        if (head == null) {
            System.out.println("DLL is empty");
            return Integer.MIN_VALUE;
        }
        
        int val = head.data;
        if (size == 1) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
        
        size--;
        return val;
    }

    public void reverse() {
        Node curr = head;
        Node prev = null;
        Node next;

        while(curr != null) {
            next = curr.next;
            curr.next = prev;
            curr.prev = next;

            prev = curr;
            curr = next;
        }
        head = prev;
    }

    // Remove node from the end of the list (Matching your comment)
    // public int removeLast() {
    //     if (head == null) {
    //         System.out.println("DLL is empty");
    //         return Integer.MIN_VALUE;
    //     }
        
    //     int val = tail.data;
    //     if (size == 1) {
    //         head = tail = null;
    //     } else {
    //         tail = tail.prev;
    //         tail.next = null;
    //     }
        
    //     size--;
    //     return val;
    // }

    // Execution Runner
    public static void main(String[] args) {
        DoublyLL dll = new DoublyLL();
        dll.addFirst(3);
        dll.addFirst(2);
        dll.addFirst(1);

        dll.print();
        dll.reverse(); 
        dll.print();

        // System.out.print("Initial list: ");
        // dll.print(); // Output: 1 <-> 2 <-> 3 <-> null
        // System.out.println("List Size:    " + dll.size); // Output: 3
        
        // System.out.println("\n--- Removing First Element ---");
        // dll.removeFirst();
        // dll.print(); // Output: 2 <-> 3 <-> null
        // System.out.println("List Size:    " + dll.size); // Output: 2
        
        // System.out.println("\n--- Removing Last Element ---");
        // dll.removeLast();
        // dll.print(); // Output: 2 <-> null
        // System.out.println("List Size:    " + dll.size); // Output: 1
    }
}
