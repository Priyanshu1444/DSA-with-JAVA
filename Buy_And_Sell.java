public class Buy_And_Sell { 
    public static int buyAndsellstocks(int prices[]) { 
        int buyPrice = Integer.MAX_VALUE; 
        int maxProfit = 0; 
        
        for (int i = 0; i < prices.length; i++) { 
            // Profit scenario: If the current price is higher than our buy price
            if (buyPrice < prices[i]) { 
                int profit = prices[i] - buyPrice; 
                maxProfit = Math.max(maxProfit, profit); 
            } else { 
                // Update the lowest buy price seen so far
                buyPrice = prices[i]; 
            } 
        } 
        
        // Return statement moved OUTSIDE the loop
        return maxProfit; 
    } 

    public static void main(String args[]) { 
        int prices[] = {7, 1, 5, 3, 6, 4}; 
        System.out.println(buyAndsellstocks(prices)); 
    } 
}
