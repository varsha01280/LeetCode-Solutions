class Solution {
    public int maxProfit(int[] prices) {
        int l=0;
        int r=1;
        int maxprofit=0;
        int price;
        while(r<prices.length){
            if(prices[l]<prices[r]){
                price=prices[r]-prices[l];
                maxprofit=Math.max(maxprofit,price);
            }
            else{
                l=r;
            }
            r++;
        }
        return maxprofit;
    }
}
