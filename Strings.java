// import java.util.Scanner;

public class Strings{
    public static void printLetters(String str) {
        for(int i=0; i<str.length(); i++) {
            System.out.println(str.charAt(i) + " ");
        }
        System.out.println();
    }    
    public static void main(String args[]) {
        // char arr[] = {'a', 'b', 'c', 'd'};
        // String str = "abcd";
        // String str2 = new String("xyz@1234");

        // // Strings are immutable

        // Scanner sc = new Scanner(System.in);
        // String name;
        // name = sc.nextLine();
        // System.out.println(name);

        // String fullname = "NITIN UPADHYAY";
        // System.out.println(fullname.length());
        
        //Concatenation
        String fistName = "NITIN";
        String lastName = "UPADHYAY";
        String fullName = fistName + " " + lastName;
        //System.out.println(fullName + " is this");
        // System.out.println(fullName.charAt(0));
    

        printLetters(fullName);
    }





}