import java.util.Scanner;

public class GameLoop {

    static char[] board = {'1','2','3','4','5','6','7','8','9'};
    static char currentPlayer = 'X';

    public static void playerMove() {
        Scanner sc = new Scanner(System.in);
        int move;

        System.out.print("Player " + currentPlayer + " enter position (1-9): ");
        move = sc.nextInt() - 1;

        if(board[move] != 'X' && board[move] != 'O') {
            board[move] = currentPlayer;
        } else {
            System.out.println("Invalid move! Try again.");
            playerMove();
        }
    }

    public static boolean checkDraw() {
        for(char c : board) {
            if(c != 'X' && c != 'O') {
                return false;
            }
        }
        return true;
    }

    public static void switchTurn() {
        if(currentPlayer == 'X')
            currentPlayer = 'O';
        else
            currentPlayer = 'X';
    }

    public static void main(String[] args) {

        boolean gameOver = false;

        while(!gameOver) {

            playerMove();

            if(checkWin()) {
                System.out.println("Player " + currentPlayer + " wins!");
                gameOver = true;
            }
            else if(checkDraw()) {
                System.out.println("Game is a draw!");
                gameOver = true;
            }
            else {
                switchTurn();
            }
        }
    }

    public static boolean checkWin() {

        int[][] winPatterns = {
                {0,1,2},{3,4,5},{6,7,8},
                {0,3,6},{1,4,7},{2,5,8},
                {0,4,8},{2,4,6}
        };

        for(int[] pattern : winPatterns) {
            if(board[pattern[0]] == currentPlayer &&
                    board[pattern[1]] == currentPlayer &&
                    board[pattern[2]] == currentPlayer) {
                return true;
            }
        }

        return false;
    }
}