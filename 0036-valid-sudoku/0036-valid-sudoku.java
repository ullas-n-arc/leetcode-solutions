class Solution {
    public boolean isValidSudoku(char[][] board) {
        int n=board.length;
        int m=board[0].length;
        //checling row
        for(int i=0;i<n;i++){
            if(!solve(board,i,0,i,m-1)) return false;
        }
        //checking columms
        for(int i=0;i<m;i++){
            if(!solve(board,0,i,n-1,i)) return false;
        }
        //checking each grid
        for(int i=0;i<n;i+=3){
            for(int j=0;j<m;j+=3){
                if(!solve(board,i,j,i+2,j+2)) return false;
            }
        }
        return true;
    }
    boolean solve(char[][] board,int startRow,int startCol,int endRow,int endCol){
        int count[]=new int[10];
        for(int i=startRow;i<=endRow;i++){
            for(int j=startCol;j<=endCol;j++){
                if(board[i][j]!='.'){
                    count[board[i][j]-'0']++;
                }
            }
        }
        for(int i=0;i<10;i++){
            if(count[i]>1) return false;
        }
        return true;
    }
}