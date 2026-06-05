class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int value=image[sr][sc];
        if(value==color){
            return image;
        }
        
      dfs(image,sr,sc,color,value);
        return image;
    }
    public void dfs(int[][] image, int sr, int sc, int color,int value){
        if(sr<0 || sr>=image.length ||sc<0 ||sc>=image[0].length){
            return;
        }
        if(image[sr][sc]!=value){
            return;
        }
        image[sr][sc]=color;
		dfs(image,sr,sc-1,color,value);
        dfs(image,sr,sc+1,color,value);
        dfs(image,sr-1,sc,color,value);
        dfs(image,sr+1,sc,color,value);
    }
}
