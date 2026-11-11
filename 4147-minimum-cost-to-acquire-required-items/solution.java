class Solution {
    public long minimumCost(int cost1, int cost2, int costBoth, int need1, int need2) {
        long limit=Math.min(need1,need2);
        long cost=limit*Math.min(costBoth, cost1+cost2);
        long n1=need1-limit;
        long n2=need2-limit;
        cost+=n1*Math.min(cost1,costBoth);
        cost+=n2*Math.min(cost2,costBoth);
        return cost;
    }
}
