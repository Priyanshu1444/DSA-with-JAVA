public class RecursiveSearch {
    // Custom Node structure (Replaced the incorrect org.w3c.dom.Node import)
    public static class Node {
        int data;
        public Node next;
        
        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public Node head;

    // Helper to add at the beginning
    public void addFirst(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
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

    // YOUR HELPER METHOD
    public int helper(Node head, int key) {   // Time Complexity: O(n)
        if(head == null) {
            return -1;
        }

        if(head.data == key) {
            return 0;
        }
        int idx = helper(head.next, key);
        if(idx == -1) {
            return -1;
        }

        return idx + 1;
    }

    // YOUR RECURSIVE SEARCH METHOD
    public int recSearch(int key) {
        return helper(head, key);
    }

    public static void main(String[] args) {
        RecursiveSearch ll = new RecursiveSearch();
        ll.addFirst(2);  // List: 2
        ll.addFirst(1);  // List: 1 -> 2
        ll.addFirst(4);  // List: 4 -> 1 -> 2
        ll.addFirst(5);  // List: 5 -> 4 -> 1 -> 2
        ll.addFirst(3);  // List: 3 -> 5 -> 4 -> 1 -> 2

        System.out.print("Linked List: ");
        ll.print();

        // Testing the recursive search
        System.out.println("Index of 3: " + ll.recSearch(3));
        System.out.println("Index of 10: " + ll.recSearch(10));
    }
}
