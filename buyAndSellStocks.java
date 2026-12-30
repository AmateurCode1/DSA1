class Solution {
    public int maxProfit(int[] prices) {
        
        int i=0, j= 1;
        int profit = 0;
        while(i < prices.length && j < prices.length){
            int temp_prof = 0;
            if(prices[i] >= prices[j]){
                i = j;
                j += 1;
            }
            else{
                temp_prof = prices[j] - prices[i];
                j++;
                profit = Math.max(profit, temp_prof);
            }   
        }
        return profit;
    }