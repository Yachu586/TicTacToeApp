import java.util.Random;

public class Toss {
    public static void main(String[] args) {

        Random random = new Random();

        int toss = random.nextInt(2); // 0 or 1

        char playerSymbol;
        char computerSymbol;
        String firstPlayer;

        if (toss == 0) {
            playerSymbol = 'X';
            computerSymbol = 'O';
            firstPlayer = "Player";
        } else {
            playerSymbol = 'O';
            computerSymbol = 'X';
            firstPlayer = "Computer";
        }

        System.out.println("Player Symbol: " + playerSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);
        System.out.println("First Turn: " + firstPlayer);
    }
}