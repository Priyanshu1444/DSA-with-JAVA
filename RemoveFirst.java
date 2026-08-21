public class RemoveFirst {
     
    public static class Node { 
        int data; 
        Node next; 
        public Node(int data) { 
            this.data = data; 
            this.next = null; 
        } 
    } 

    public static Node head; 
    public static Node tail; 
    public static int size; 

    public void addFirst(int data) { 
        Node newNode = new Node(data); 
        size++; 
        if(head == null) { 
            head = tail = newNode; 
            return; 
        } 
        newNode.next = head; 
        head = newNode; 
    } 

    public void addLast(int data) { 
        Node newNode = new Node(data); 
        size++; 
        if(head == null){ 
            head = tail = newNode; 
            return; 
        } 
        tail.next = newNode; 
        tail = newNode; 
    } 

    public void print() { 
        if(head == null) { 
            System.out.println("LL is empty"); 
            return; 
        } 
        Node temp = head; 
        while(temp != null) { 
            System.out.print(temp.data + "->"); 
            temp = temp.next; 
        } 
        System.out.println("null"); 
    } 

    public void add(int idx, int data) {
        if(idx == 0) {
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        Node temp = head;
        int i = 0;

        while(i < idx-1 && temp != null) {
            temp = temp.next;
            i++;
        }

        if (temp == null) {
            System.out.println("Index out of bounds");
            return;
        }

        size++; 
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public int removeFirst() {
        if(size == 0) {
            System.out.println("LL is empty");
            return Integer.MIN_VALUE;
        } else if(size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;
    }

    public static void main(String[] args) { 
        // Fixed: Instantiated the correct class name "RemoveFirst"
        RemoveFirst ll = new RemoveFirst();   
        
        ll.addFirst(2); 
        ll.addFirst(1); 
        ll.addLast(4);
        ll.addLast(5); 
        ll.add(2, 3); // Inserts 3 at index 2

        System.out.print("Original List: ");
        ll.print();
        
        int removedVal = ll.removeFirst();
        System.out.println("Removed Value: " + removedVal);
        
        System.out.print("Updated List:  ");
        ll.print();
        System.out.println("Updated Size:  " + RemoveFirst.size);
    } 
}
