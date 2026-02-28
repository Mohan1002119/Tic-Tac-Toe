package tic;

public class Board {
     private char[][] board;
     private int n;

    public Board(int n) {
        this.n = n;
        board = new char[n][n];
        initBoard();
    }

    public void initBoard(){
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j] = '_';
            }
        }
    }

    public void printBoard(){
        for(int i=0;i<n;i++){
            System.out.print("| ");
            for(int j=0;j<n;j++){
                System.out.print(board[i][j]+ " | ");
            }
            System.out.println();
        }
    }

    public boolean isValidMove(int row,int col){
        return row>=0 && row<n && col>=0 && col<n && board[row][col] == '_';
    }

    public void placeMove(int row,int col,char player){
        board[row][col] = player;
    }

    public boolean checkWin(int row,int col,char player){
        boolean r = true, c = true, d1 = true, d2 = true;
        for(int i=0;i<n;i++){
            if(board[row][i] != player) r = false;
            if(board[i][col] != player) c = false;
            if(board[i][i] != player) d1 = false;
            if(board[i][n-i-1] != player)  d2 = false;
        }
        return r || c || d1 || d2;
    }

    public boolean isBoardFull(){
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(board[i][j]=='_') return false;
            }
        }
        return true;
    }
}
