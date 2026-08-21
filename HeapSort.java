import java.util.*;

public class HeapSort {
    
    // Corrected heapify logic
    public static void heapify(int arr[], int i, int size) {
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        int maxIdx = i;

        // FIX: Correctly assign left to maxIdx
        if (left < size && arr[left] > arr[maxIdx]) {
            maxIdx = left;
        }

        if (right < size && arr[right] > arr[maxIdx]) {
            maxIdx = right;
        }

        if (maxIdx != i) {
            // swap
            int temp = arr[i];
            arr[i] = arr[maxIdx];
            arr[maxIdx] = temp;

            // Recursively heapify the affected sub-tree
            heapify(arr, maxIdx, size);
        }
    }

    // FIX: Created a distinct heapsort method
    public static void heapsort(int arr[]) {
        int n = arr.length;

        // Step 1: Build maxHeap (rearrange array)
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, i, n);
        }

        // Step 2: One by one extract an element from heap
        for (int i = n - 1; i > 0; i--) {
            // Move current root to end (swap largest-first with last)
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
             
            // Call max heapify on the reduced heap
            heapify(arr, 0, i);
        }
    }

    // FIX: Maintained only one main execution entry point
    public static void main(String[] args) {
        int arr[] = {1, 2, 4, 5, 3};
        
        heapsort(arr);

        // Print sorted array
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
