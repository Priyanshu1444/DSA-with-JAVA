public class Bubble_Sort { 
    public static void bubblesort(int arr[]) { 
        for(int turn = 0; turn<arr.length-1; turn++) { 
            for(int j=0; j<arr.length-1-turn; j++) { 
                if(arr[j] > arr[j+1]) { 
                    //swap 
                    int temp = arr[j]; 
                    // Move the smaller element forward
                    arr[j] = arr[j+1]; 
                    arr[j+1] = temp; 
                } 
            } 
        } 
    } 

    public static void printArr(int arr[]) { 
        for(int i=0; i<arr.length; i++) { 
            System.out.print(arr[i] + " "); 
        } 
        System.out.println(); 
    } 

    public static void main(String[] args) { 
        int arr[] = {5,4,1,3,2}; 
        System.out.print("Original Array: ");
        printArr(arr);

        bubblesort(arr); 

        System.out.print("Sorted Array: ");
        printArr(arr); // Added this to display output
    } 
}
