public class Findremoventhnodefromend  {
    // Node structure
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

    // Helper to add at the end
    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    // Helper to add at a specific index
    public void add(int idx, int data) {
        if (idx == 0) {
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        Node temp = head;
        int i = 0;
        while (i < idx - 1 && temp != null) {
            temp = temp.next;
            i++;
        }
        if (temp != null) {
            newNode.next = temp.next;
            temp.next = newNode;
        }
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

    // Method to delete nth node from end
    public void deleteNthfromEnd(int n) {
        int sz = 0;
        Node temp = head;
        while (temp != null) {
            temp = temp.next;
            sz++;
        }

        if (n == sz) {
            head = head.next; // remove first
            return;
        }

        int i = 1;
        int iToFind = sz - n;
        Node prev = head;
        while (i < iToFind) {
            prev = prev.next;
            i++;
        }
        prev.next = prev.next.next;
    }

    // ADDED MAIN METHOD TO RUN THE CODE
    public static void main(String[] args) {
        FindRemoveNthnodefromEnd ll = new FindRemoveNthnodefromEnd();
        
        // Building the list: 1 -> 2 -> 3 -> 4 -> 5
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(4);
        ll.addLast(5);
        ll.add(2, 3);

        System.out.print("Original List: ");
        ll.print();

        // Remove 3rd node from the end (which is 3)
        ll.deleteNthfromEnd(3);

        System.out.print("After Deletion: ");
        ll.print();       
    }
}
