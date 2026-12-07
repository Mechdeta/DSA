class Pair{
    int i,j,wht;
    public Pair(int i,int j,int wht){
        this.i=i;
        this.j=j;
        this.wht=wht;
    }
}
class Solution {
    public int orangesRotting(int[][] grid) {
        int fresh=0;
        int time=0;
        Queue<Pair> q=new LinkedList<>();
        int m=grid.length;
        int n=grid[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==2){
                    q.add(new Pair(i,j,0));
                }else if(grid[i][j]==1){
                    fresh++;
                }
            }
        }
        int[] di={-1,1,0,0};
        int[] dj={0,0,-1,1};

        while(!q.isEmpty()){
            Pair p=q.poll();
            time=Math.max(time,p.wht);

            for(int k=0;k<4;k++){
                int ni=p.i+di[k];
                int nj=p.j+dj[k];
                if(ni>=0&&ni<m&&nj>=0&&nj<n){
                    if(grid[ni][nj]==1){
                        grid[ni][nj]=2;
                        q.add(new Pair(ni,nj,p.wht+1));
                        fresh--;
                    }
                }
            }
            
        }
        return fresh==0?time:-1;
    }
}