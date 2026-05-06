import java.util.Random;

public class ComputerMove {

    static char[] board = {'1','2','3','4','5','6','7','8','9'};

    public static boolean isValidMove(int pos) {
        if(board[pos] != 'X' && board[pos] != 'O') {
            return true;
        }
        return false;
    }

    public static void computerMove() {

        Random random = new Random();
        int move;

        do {
            move = random.nextInt(9); // generates 0–8
        } while(!isValidMove(move));

        board[move] = 'O';  // computer symbol
        System.out.println("Computer placed O in position " + (move + 1));
    }

    public static void main(String[] args) {
        computerMove();
    }
}