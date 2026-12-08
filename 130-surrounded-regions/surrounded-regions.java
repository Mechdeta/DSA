class Solution {
    public void dfs(int i,int j,char[][] board){
        int m=board.length;
        int n=board[0].length;
        if(i<0||i>=m||j<0||j>=n||board[i][j]!='O')return;
        board[i][j]='#';
        int[] di={-1,1,0,0};
        int[] dj={0,0,-1,1};
        for(int k=0;k<4;k++){
            dfs(i+di[k],j+dj[k],board);
        }
    }
    public void solve(char[][] board) {
        int m=board.length;
        int n=board[0].length;
        for(int i=0;i<n;i++){
            dfs(0,i,board);
            dfs(m-1,i,board);
        }
        for(int j=0;j<m;j++){
            dfs(j,0,board);
            dfs(j,n-1,board);
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(board[i][j]=='O'){
                    board[i][j]='X';
                }else if(board[i][j]=='#'){
                    board[i][j]='O';
                }
            }
        }
    }
}