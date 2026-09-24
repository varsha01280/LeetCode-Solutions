class Solution {
    public int findTheWinner(int n, int k) {
        List<Integer> ls=new ArrayList<>();
        for(int i=1;i<=n;i++){
            ls.add(i);
        }
        int currentIndex=0;
        while(ls.size()>1){
            int removeindex=(currentIndex+k-1)%ls.size();
            ls.remove(removeindex);
            currentIndex=removeindex;
        }
        return ls.get(0);
    }
}
