class Solution {
    public int dfs(int i,int j,int[][] grid){
        int m=grid.length;
        int n=grid[0].length;
        if(i<0||i>=m||j<0||j>=n||grid[i][j]==0)return 0;
        int count=1;
        grid[i][j]=0;
        int[] di={-1,1,0,0};
        int[] dj={0,0,-1,1};
        for(int k=0;k<4;k++){
            count+=dfs(i+di[k],j+dj[k],grid);
        }
        return count;
    }
    public int maxAreaOfIsland(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int max=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1){
                    int count=dfs(i,j,grid);
                    max=Math.max(max,count);
                }
            }
        }
        return max;
    }
}