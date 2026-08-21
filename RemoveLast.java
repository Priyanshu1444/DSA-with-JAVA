public class RemoveLast {
     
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

    public int removeLast() {
        if (size == 0) {
            System.out.println("LL is empty");
            return Integer.MIN_VALUE;
        } else if (size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        
        // Traverse to find the second-to-last node
        Node prev = head;
        for (int i = 0; i < size - 2; i++) {
            prev = prev.next;
        }
        
        int val = tail.data; 
        prev.next = null;    
        tail = prev;         
        size--;              
        return val;
    }

    

    public static void main(String[] args) { 
        // Instantiated the correct class name "RemoveLast"
        RemoveLast ll = new RemoveLast();   
        
        ll.addFirst(2); 
        ll.addFirst(1); 
        ll.addLast(3);
        ll.addLast(4);
        
        System.out.print("Original List: ");
        ll.print(); // Prints: 1->2->3->4->null
        
        int removedVal = ll.removeLast();
        System.out.println("Removed Value: " + removedVal); // Prints: 4
        
        System.out.print("Updated List:  ");
        ll.print(); // Prints: 1->2->3->null
        System.out.println("Updated Size:  " + RemoveLast.size); // Prints: 3
    } 
}


