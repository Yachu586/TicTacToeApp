public static boolean checkWin(char[] board, char player) {

    int[][] winPatterns = {
            {0,1,2}, {3,4,5}, {6,7,8},   // rows
            {0,3,6}, {1,4,7}, {2,5,8},   // columns
            {0,4,8}, {2,4,6}             // diagonals
    };

    for(int i = 0; i < winPatterns.length; i++) {

        int a = winPatterns[i][0];
        int b = winPatterns[i][1];
        int c = winPatterns[i][2];

        if(board[a] == player && board[b] == player && board[c] == player) {
            return true;
        }
    }

    return false;
}