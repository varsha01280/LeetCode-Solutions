class Solution {
    public int[] lastVisitedCell(char[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        boolean[][] visited=new boolean[m][n];
        int i=0;
        int j=0;
        while(true){
                visited[i][j]=true;
            int ni=i; //row
            int nj=j; //col
                if(grid[i][j]=='R'){
                    nj++;
                }
                else if(grid[i][j]=='L'){
                    nj--;
                }
                else if(grid[i][j]=='D'){
                    ni++;
                }
                else if(grid[i][j]=='U'){
                    ni--;
                }
                if(ni>=m ||ni<0 ||nj>=n || nj<0 ||visited[ni][nj]){
                    return new int[]{i,j};
                }
            i=ni;
            j=nj;
            }
    }
}
