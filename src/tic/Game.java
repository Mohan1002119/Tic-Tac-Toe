package tic;

import java.util.Scanner;

public class Game {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no of Rows:");
        int n = sc.nextInt();

        Board board = new Board(n);
        Player player = new Player('X');

        System.out.println("Welcome to the Tic Tac Toe Game!");

        boolean gameEnded = false;

        while(!gameEnded){
            board.printBoard();
            System.out.println(player.getSymbol() + " Player Enter Your move (row and column starting from 1):");
            int row = sc.nextInt() - 1;
            int col = sc.nextInt() - 1;

            if(!board.isValidMove(row,col)){
                System.out.println("It is Invalid Move Please Enter a Valid Move!");
                continue;
            }

            board.placeMove(row,col,player.getSymbol());

            if(board.checkWin(row,col, player.getSymbol())){
                board.printBoard();
                System.out.println(player.getSymbol()+" Player Wins!");
                gameEnded = true;
            }

            else if(board.isBoardFull()){
                board.printBoard();
                System.out.println("Board Full Match is Draw!");
                gameEnded = true;
            }else{
                player.switchPlayer();
            }
        }
        sc.close();
    }
}