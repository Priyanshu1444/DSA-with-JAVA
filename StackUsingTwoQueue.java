import java.util.*;

public class StackUsingTwoQueue {
    static class Stack {
        static Queue<Integer> q1 = new LinkedList<>();
        static Queue<Integer> q2 = new LinkedList<>();

        // Stack is empty if the primary queue is empty
        public static boolean isEmpty() {
            return q1.isEmpty();
        }

        // Always push to the primary queue (O(1) complexity)
        public static void push(int data) {
            q1.add(data);
        }

        // Move elements to q2, leave the last one, then swap names (O(N) complexity)
        public static int pop() {
            if (isEmpty()) {
                System.out.println("empty stack");
                return -1;
            }

            // Leave only the last element in q1
            while (q1.size() > 1) {
                q2.add(q1.remove());
            }

            // The last element is the stack pop value
            int top = q1.remove();

            // Swap the references of q1 and q2
            Queue<Integer> temp = q1;
            q1 = q2;
            q2 = temp;

            return top;
        }

        // Similar to pop, but keep the last element and add it to q2 (O(N) complexity)
        public static int peek() {
            if (isEmpty()) {
                System.out.println("empty stack");
                return -1;
            }

            while (q1.size() > 1) {
                q2.add(q1.remove());
            }

            int top = q1.remove();
            q2.add(top); // Put it back since it's just a peek

            // Swap the references of q1 and q2
            Queue<Integer> temp = q1;
            q1 = q2;
            q2 = temp;

            return top;
        }
    }

    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);

        // Standard way to empty a stack using pop()
        while (!s.isEmpty()) {
            System.out.println(s.pop());
        }
    }
}

