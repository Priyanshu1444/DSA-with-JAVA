public class RemoveCycle {

    // 1. Made static so it can be instantiated inside static contexts
    static class Node {
        int data;
        Node next;
        Node(int d) {
            data = d;
            next = null;
        }
    }

    // 2. Made static so main can access it seamlessly
    static class DetectingCycle {
        Node head;

        // Helper method to check if a cycle exists
        public boolean isCycle() {
            Node slow = head;
            Node fast = head;
            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
                if (slow == fast) {
                    return true;
                }
            }
            return false;
        }

        public static void removeCycle(DetectingCycle list) {
            if (list.head == null || list.head.next == null) {
                return;
            }

            Node slow = list.head;
            Node fast = list.head;
            boolean cycle = false;

            // Detect cycle using fast and slow pointers
            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
                if (fast == slow) {
                    cycle = true;
                    break;
                }
            }

            if (!cycle) {
                return;
            }

            // Find the start of the cycle
            slow = list.head;
            
            // Special Case: Cycle starts at the head node
            if (slow == fast) {
                while (fast.next != slow) {
                    fast = fast.next;
                }
                fast.next = null; // Break cycle
                return;
            }

            // Standard Case: Cycle starts somewhere in the middle
            Node prev = null;
            while (slow != fast) {
                prev = fast;
                slow = slow.next;
                fast = fast.next;
            }

            // Sever the link pointing to the start node
            prev.next = null;
        }

        public static void main(String[] args) {
            // FIXED: Instantiate DetectingCycle, not RemoveCycle
            DetectingCycle list = new DetectingCycle();

            // Creating a cyclic linked list: 1 -> 2 -> 3 -> (points back to 1)
            list.head = new Node(1);
            Node temp = new Node(2);
            list.head.next = temp; 
            list.head.next.next = new Node(3);
            list.head.next.next.next = list.head; // Creates the cycle

            System.out.println("Does cycle exist? " + list.isCycle());
            removeCycle(list);
            System.out.println("Does cycle exist after removal? " + list.isCycle());
        }
    }
}
