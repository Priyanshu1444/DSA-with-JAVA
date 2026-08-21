public class AddinMiddleLL {
     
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

    public void addFirst(int data) { 
        Node newNode = new Node(data); 
        if(head == null) { 
            head = tail = newNode; 
            return; 
        } 
        newNode.next = head; 
        head = newNode; 
    } 

    public void addLast(int data) { 
        Node newNode = new Node(data); 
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

        // Loop runs until temp points to the node right before the insertion index
        while(i < idx-1 && temp != null) {
            temp = temp.next;
            i++;
        }

        // Optional safety check for out-of-bounds indices
        if (temp == null) {
            System.out.println("Index out of bounds");
            return;
        }

        // i = idx-1; temp points to the previous node
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public static void main(String[] args) { 
        // Fixed: Instantiated AddinMiddleLL instead of LinkedList
        //AddinMiddleLL ll = new AddinMiddleLL();
        LinkedListLL ll = new LinkedListLL();   
        ll.addFirst(2); 
        ll.addFirst(1); 
        ll.addLast(4);
        ll.addLast(5); 
        ll.addLast(4); 
        
        // Inserts 9 at index 2 (between 2 and 3)
        ll.add(2, 3);

        ll.print();
        System.out.println(ll.size);
    } 
}
