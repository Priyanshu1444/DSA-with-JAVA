public class IterativeSearch {
    // Custom Node structure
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

    // FIXED: Added 'int' return type to your method
    public int itrSearch(int key) {      // Time Complexity: O(n)
        Node temp = head;
        int i = 0; 

        while(temp != null) {
            if(temp.data == key) {   // Key found
                return i;
            }
            temp = temp.next;
            i++;
        }

        // Key not found
        return -1;
    }

    public static void main(String[] args) {
        // Instantiate the consolidated class
        IterativeSearch ll = new IterativeSearch();
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addFirst(4);
        ll.addFirst(5);
        ll.addFirst(3);

        System.out.print("Linked List: ");
        ll.print();

        // Testing the iterative search
        System.out.println("Index of 3: " + ll.itrSearch(3));
        System.out.println("Index of 10: " + ll.itrSearch(10));
    }
}
