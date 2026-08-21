import java.util.Scanner;

public class ArrayCreated {
    // 1. Changed return type from void to boolean
    public static boolean search(int[][] matrix, int key) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == key) {
                    System.out.println("found at cell (" + i + "," + j + ")");
                    return true;
                }
            }
        }
        System.out.println("key not found");
        return false;
    }

    public static void main(String[] args) {
        int[][] matrix = new int[3][3];
        int n = matrix.length;
        int m = matrix[0].length;
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter " + (n * m) + " elements for the matrix:");
        // 2. Loop exclusively handles user input
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                matrix[i][j] = sc.nextInt();
            }
        } // Closed the input loop properly here

        System.out.println("The entered matrix is:");
        // 3. Independent loop to safely print out the entire populated matrix
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        
        // 4. Performs the search after the complete input and output processes
        search(matrix, 5);
        
        sc.close(); // Good practice to close the scanner resource
    }
}
