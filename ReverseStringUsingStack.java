import java.util.Stack;

public class ReverseStringUsingStack {
    public static void pushAtBottom(Stack<Integer> s, int data) {
        if(s.isEmpty()) {
            s.push(data);
            return;
        }
        int top = s.pop();
        pushAtBottom(s, data);
        s.push(top);
    }

    // FIX 1: 'void' ko badal kar 'String' kiya kyunki ye function value return kar raha hai
    public static String reverseString(String str) {
        Stack<Character> s = new Stack<>();
        int idx = 0;
        while(idx < str.length()) {
            s.push(str.charAt(idx));
            idx++;
        }

        StringBuilder result = new StringBuilder("");
        while(!s.isEmpty()) {
            char curr = s.pop();
            result.append(curr);
        }

        return result.toString();
    }
    
    public static void main(String[] args) {
        String str = "abc";
        // FIX 2: 'Str' ko badal kar 'str' kiya taaki variable ka naam sahi ho
        String result = reverseString(str);
        System.out.println(result);
    } // FIX 3: Main method ka closing bracket lagaya
}
