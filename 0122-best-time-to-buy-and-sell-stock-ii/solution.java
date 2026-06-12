class Solution {
    public int maxProfit(int[] prices) {
        int l=0;
        int r=1;
        int price=0;
        for(int i=1;i<prices.length;i++){
            if(prices[i]>prices[i-1]){
                 price+=prices[i]-prices[i-1];
            }
        }
        return price;
    }
}
