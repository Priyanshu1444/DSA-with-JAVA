public class Sizell {
     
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
    // Added: Class variable to track the size of the linked list
    public static int size; 

    public void addFirst(int data) { 
        Node newNode = new Node(data); 
        size++; // Increment size
        if(head == null) { 
            head = tail = newNode; 
            return; 
        } 
        newNode.next = head; 
        head = newNode; 
    } 

    public void addLast(int data) { 
        Node newNode = new Node(data); 
        size++; // Increment size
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

        size++; // Increment size after validation
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public static void main(String[] args) { 
        // Fixed: Instantiated the correct class name "Sizell"
        Sizell ll = new Sizell();   
        
        ll.addFirst(2); 
        ll.addFirst(1); 
        ll.addLast(4);
        ll.addLast(5); 
        ll.addLast(6); // Changed from duplicate 4 to make the sequence clear
        
        ll.add(2, 3); // Inserts 3 at index 2

        ll.print();
        
        // Fixed: This now reads the updated class variable
        System.out.println("Size of LL: " + Sizell.size); 
    } 
}
