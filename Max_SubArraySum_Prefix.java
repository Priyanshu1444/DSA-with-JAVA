public class Max_SubArraySum_Prefix { 
    public static void maxSubarraySum(int numbers[]){ 
        int currSum = 0; 
        int maxSum = Integer.MIN_VALUE; 
        int prefix[] = new int[numbers.length]; 
        
        prefix[0] = numbers[0]; 
        // calculate prefix array 
        for(int i=1; i<prefix.length; i++) { 
            prefix[i] = prefix[i-1] + numbers[i]; 
        } 
        
        for(int i=0; i<numbers.length; i++){ 
            int start = i; 
            for(int j=i; j<numbers.length; j++){ 
                int end = j; 
                
                // Fixed: Changed currsum to currSum
                currSum = start == 0 ? prefix[end] : prefix[end] - prefix[start-1]; 
                
                // Fixed: Changed maxsum and currsum to maxSum and currSum
                if(maxSum < currSum) { 
                    maxSum = currSum; 
                } 
            } 
        } 
        // Fixed: Changed maxsum to maxSum
        System.out.println("max sum = " + maxSum); 
    } 

    public static void main(String[] args) { 
        int numbers[] = {2, 4, 6, 8, 10}; 
        // Fixed: Changed method name from maxsubArrays to maxSubarraySum
        maxSubarraySum(numbers); 
    } 
}
