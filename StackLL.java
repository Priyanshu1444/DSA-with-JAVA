//stack using linkedlist ->>>>>>>

public class StackLL { 
    // Node class represents each element in the Linked List
    static class Node { 
        int data; 
        Node next; 

        Node(int data) { 
            this.data = data; 
            this.next = null; 
        } 
    } 

    // Stack class handles LIFO operations
    static class Stack { 
        // Removed static: Each stack instance now gets its own isolated head pointer
        private Node head = null; 

        // Check if the stack is empty
        public boolean isEmpty() { 
            return head == null; 
        } 

        // Push: Insert an element at the top of the stack (O(1))
        public void push(int data) { 
            Node newNode = new Node(data); 
            if (isEmpty()) { 
                head = newNode; 
                return; 
            } 
            newNode.next = head; 
            head = newNode; 
        } 

        // Pop: Remove and return the top element (O(1))
        public int pop() { 
            if (isEmpty()) { 
                System.out.println("Stack Underflow!");
                return -1; 
            } 
            int top = head.data; 
            head = head.next; 
            return top; 
        } 

        // Peek: View the top element without removing it (O(1))
        public int peek() { 
            if (isEmpty()) { 
                return -1; 
            } 
            return head.data; 
        } 
    } 

    public static void main(String[] args) { 
        Stack s = new Stack(); 
        s.push(1); 
        s.push(2); 
        s.push(3); 

        // Expected Output: Prints 3, 2, 1 sequentially
        while (!s.isEmpty()) { 
            System.out.println(s.peek()); 
            s.pop(); 
        } 
    } 
}
