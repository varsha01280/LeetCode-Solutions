class Solution {
    public void setZeroes(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        boolean[] setrow=new boolean[m];
        boolean[] setcol=new boolean[n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(matrix[i][j]==0){
                    setrow[i]=true;
                    setcol[j]=true;
                }
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(setrow[i]||setcol[j]){
                    matrix[i][j]=0;
                }
            }
        }
    }
}
