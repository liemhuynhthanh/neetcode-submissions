class Solution {
    public int maxProfit(int[] prices) {
        int left=0;
        int right=1;
        int profit =0;
        int size= prices.length;
        while(left<right && right<size){
            if(prices[left]>prices[right]){
                left=right;
            }
            if(profit<=(prices[right]-prices[left])){
            profit=prices[right]-prices[left];
            }
        
            right++;
                
            
        }
        return profit;
    }
}
