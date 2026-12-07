class Solution {
    public void help(int i,int j,char[][] board){
        int m=board.length;
        int n=board[0].length;
        if(i<0||i>=m||j<0||j>=n||board[i][j]!='X')return;
        board[i][j]='.';
        help(i-1,j,board);
        help(i,j-1,board);
        help(i+1,j,board);
        help(i,j+1,board);
    }
    public int countBattleships(char[][] board) {
        int m=board.length;
        int n=board[0].length;
        int count=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(board[i][j]=='X'){
                    count++;
                    help(i,j,board);
                }
            }
        }
        return count;
    }
}