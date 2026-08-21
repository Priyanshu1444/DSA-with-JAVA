import java.util.Arrays;

public class Insertion_Sort { 
    public static void insertionsort(int arr[]) { 
        // Start loop at 1 since a single element at index 0 is already sorted
        for(int i = 1; i < arr.length; i++) { 
            int curr = arr[i]; 
            int prev = i - 1; 
            
            // Shift elements of arr[0..i-1] that are greater than curr
            while(prev >= 0 && arr[prev] > curr) { 
                arr[prev + 1] = arr[prev]; 
                prev--; 
            } 
            
            // Insert the current element into its correct position
            arr[prev + 1] = curr; 
        } 
    } 

    public static void main(String[] args) { 
        int arr[] = {5, 4, 3, 2, 1}; 
        
        System.out.println("Before sorting: " + Arrays.toString(arr));
        insertionsort(arr); 
        System.out.println("After sorting: " + Arrays.toString(arr));
    } 
}
