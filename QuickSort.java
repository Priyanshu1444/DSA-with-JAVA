public class QuickSort { 
    
    public static void printArray(int arr[]) { 
        for(int i=0; i<arr.length; i++) { 
            System.out.print(arr[i]+" "); 
        } 
        System.out.println(); 
    } 

    public static void quickSort(int arr[], int si, int ei) { 
        // FIX 1: Added base case condition to prevent infinite recursion
        if (si < ei) {
            int pIdx = partition(arr, si, ei); 
            quickSort(arr, si, pIdx-1); // left side
            quickSort(arr, pIdx+1, ei); // right side
        }
    } 

    public static int partition(int arr[], int si, int ei) { 
        int pivot = arr[ei]; 
        int i = si-1; 

        for(int j=si; j<ei; j++) { 
            if(arr[j] <= pivot) { 
                i++; 
                // swap elements smaller than pivot
                int temp = arr[j]; 
                arr[j] = arr[i]; 
                arr[i] = temp; 
            } 
        } 
        
        // FIX 2: Correctly place the pivot element at its right index (i + 1)
        i++; 
        int temp = arr[ei]; 
        arr[ei] = arr[i]; 
        arr[i] = temp; 
        
        return i; // return pivot index
    } 

    public static void main(String[] args) { 
        int arr[] = {6, 3, 9, 8, 2, 5}; 
        quickSort(arr, 0, arr.length-1); 
        
        // FIX 3: Fixed typo from printArr to printArray
        printArray(arr); 
    } 
}
