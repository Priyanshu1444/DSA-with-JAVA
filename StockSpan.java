import java.util.Stack; // FIX 1: ArrayList ki jagah Stack import kiya

public class StockSpan {
    public static void stockspan(int stocks[], int span[]) {
        Stack<Integer> s = new Stack<>();
        span[0] = 1;
        s.push(0);

        for(int i = 1; i < stocks.length; i++) {
            int currPrice = stocks[i];
            while(!s.isEmpty() && currPrice > stocks[s.peek()]) {
                s.pop();
            }
            if(s.isEmpty()) {
                span[i] = i + 1; // FIX 2: Extra closing bracket hataya
            } else {
                int prevHigh = s.peek();
                span[i] = i - prevHigh;
            }

            s.push(i); // FIX 3: Isko for loop ke andar daala taaki 'i' access ho sake
        }
    }

    // FIX 4: Main method ko class ke andar shift kiya
    public static void main(String args[]) {
        int stocks[] = {100, 80, 60, 70, 60, 85, 100};
        int span[] = new int[stocks.length];
        stockspan(stocks, span);

        for(int i = 0; i < span.length; i++) {
            System.out.println(span[i] + " "); // println ki jagah print kiya taaki ek line me dikhe
        }
    }
}
