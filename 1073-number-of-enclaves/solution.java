class Solution {
    class Pair{
        int m;
        int n;
        Pair(int m,int n){
            this.m=m;
            this.n=n;
        }
    }
   public int numEnclaves(int[][] grid) {
    
        int m = grid.length;
        int n = grid[0].length;

        Queue <Pair> q=new LinkedList<>();
        boolean[][] visited =new boolean[m][n];
        for (int i = 0; i < n; i++) {
            if (grid[0][i] == 1) {
                q.offer(new Pair(0,i));
                visited[0][i]=true;
            }
            if (grid[m-1][i] == 1) {
                q.offer(new Pair(m-1,i));
                visited[m-1][i]=true;
            }
        }

        for (int i = 0; i < m; i++) {
            if (grid[i][0] == 1) {
                q.offer(new Pair(i,0));
                visited[i][0]=true;
            }
            if (grid[i][n - 1] == 1) {
                q.offer(new Pair(i,n-1));
                visited[i][n-1]=true;
            }
        }

        int[] drow={-1,1,0,0};
        int[] dcol={0,0,1,-1};
        while(!q.isEmpty()){
            Pair current=q.poll();
            int nrow=current.m;
            int ncol=current.n;
            for(int i=0;i<4;i++){
                int ro=nrow+drow[i];
                int co=ncol+dcol[i];

                if(ro>=0&& co>=0&&ro<m &&co<n&& grid[ro][co]==1&&!visited[ro][co]){
                    visited[ro][co]=true;
                    q.offer(new Pair(ro,co));
                }
            }
        }
        int count=0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1&&!visited[i][j]) {
                    count++;
                }
            }
        }
        return count;
    }
}
