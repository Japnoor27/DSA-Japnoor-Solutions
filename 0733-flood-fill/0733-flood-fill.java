class Solution {
    public void dfs(int[][]image,int sc,int sr,int ori,int color){
        int n=image.length;
        int m=image[0].length;
        if(sc<0 || sr<0 || sr>=n || sc>=m )return;
        if(ori!=image[sr][sc]) return;
        image[sr][sc]=color;
        dfs(image,sc+1,sr,ori,color);
        dfs(image,sc-1,sr,ori,color);
        dfs(image,sc,sr+1,ori,color);
        dfs(image,sc,sr-1,ori,color);
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if(image[sr][sc]==color) return image;
        int ori=image[sr][sc];
        dfs(image,sc,sr,ori,color);
        return image;
    }
}