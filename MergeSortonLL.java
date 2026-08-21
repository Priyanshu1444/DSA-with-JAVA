// Simulating your Node structure for compatibility
class Node {
    int data;
    Node next;
    Node(int d) {
        data = d;
        next = null;
    }
}

public class MergeSortonLL {
    
    private Node getMid(Node head) {
        Node slow = head;
        Node fast = head.next;
        
        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow; // mid node
    }

    private Node merge(Node head1, Node head2) {
        Node mergedLL = new Node(-1); // Dummy node
        Node temp = mergedLL;

        // 1. Merge elements while both lists have data
        while(head1 != null && head2 != null) {
            if(head1.data <= head2.data) {
                temp.next = head1;
                head1 = head1.next;
            } else {
                temp.next = head2;
                head2 = head2.next;
            }
            temp = temp.next;
        }

        // 2. Append remaining elements from head1 (FIXED: Moved outside the main loop)
        while(head1 != null) {
            temp.next = head1;
            head1 = head1.next;
            temp = temp.next;
        }

        // 3. Append remaining elements from head2 (FIXED: Moved outside the main loop)
        while(head2 != null) {
            temp.next = head2;
            head2 = head2.next;
            temp = temp.next;
        }

        return mergedLL.next; // FIXED: Guaranteed return statement
    }

    public Node mergeSort(Node head) {
        // FIXED: Base case must return if list is empty OR has exactly 1 element
        if(head == null || head.next == null) {
            return head;
        }
        
        // Find mid
        Node mid = getMid(head);
        
        // Split into Left & Right halves
        Node rightHead = mid.next;
        mid.next = null;
        
        // Recursive sort
        Node newLeft = mergeSort(head);
        Node newRight = mergeSort(rightHead);

        // Merge sorted halves
        return merge(newLeft, newRight);
    }

    // Helper method to print the linked list
    public void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        // FIXED: Creating an instance of this class to call the instance methods
        MergeSortonLL sorter = new MergeSortonLL();

        // Building the list: 5 -> 4 -> 3 -> 2 -> 1
        Node head = new Node(5);
        head.next = new Node(4);
        head.next.next = new Node(3);
        head.next.next.next = new Node(2);
        head.next.next.next.next = new Node(1);

        System.out.print("Original List: ");
        sorter.printList(head);

        // Sorting the list
        head = sorter.mergeSort(head);

        System.out.print("Sorted List:   ");
        sorter.printList(head);
    }
}
