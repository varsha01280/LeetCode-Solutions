void rotate(int** matrix, int matrixSize, int* matrixColSize) {
    //int a[matrixSize][matrixSize];
    for(int i=0;i<matrixSize;i++){
        for(int j=i;j<matrixSize;j++){
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
        }
    }
    //*matrixColSize=(int*)malloc(sizeof((int*)*matrixSize));
    for(int i=0;i<matrixSize;i++){
        int l=0,r=matrixSize-1;
        while(l<r){
            int temp = matrix[i][l];
            matrix[i][l] = matrix[i][r];
            matrix[i][r] = temp;
            l++;
            r--;
        }
    }
}
