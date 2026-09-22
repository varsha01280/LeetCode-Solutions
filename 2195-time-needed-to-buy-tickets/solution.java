class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int track=0;
        for(int i=0;i<tickets.length;i++){
            if(i<=k){
                track+=Math.min(tickets[i],tickets[k]);
            }
            else{
                 track+=Math.min(tickets[i],tickets[k]-1);
            }
        }
        return track;
    }
}
