//print numbers from n to 1 in Decreasing order // 

public class Recursion {
    public static void printDec(int n) {
        // if(n == 1) {
        //     System.out.println(n);                  //STACK OVERFLOW
        //     return;
        // }
        System.out.print(n+" ");
        printDec(n-1);
    }

    public static void main(String[] args) {
        int n = 10;
        printDec(n);
    }
}