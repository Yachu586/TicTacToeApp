public class UC10DrawCheck {

    static char[] board = {'X','O','X','X','O','O','O','X','X'};

    public static boolean checkDraw(char[] board) {

        for(int i = 0; i < board.length; i++) {
            if(board[i] != 'X' && board[i] != 'O') {
                return false; // empty space exists
            }
        }

        return true; // board full → draw
    }

    public static void main(String[] args) {

        if(checkDraw(board)) {
            System.out.println("Game is a Draw!");
        } else {
            System.out.println("Game still in progress.");
        }

    }
}