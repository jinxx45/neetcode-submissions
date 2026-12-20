class Solution {
    public int maxProfit(int[] prices) {
        int left =0;  //buying point
        int right =1; //selling point
        int maxProfit =0;
        while(right< prices.length){
            if(prices[left] < prices[right]){
                int profit = prices[right] - prices[left];
                maxProfit = Math.max(profit,maxProfit);
            }else{
                left=right;
            }
            right++;
        }
        return maxProfit;
    }
}
