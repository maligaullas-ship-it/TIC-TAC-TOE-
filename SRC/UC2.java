import java.util.Random;

public class TicTacToe {

    static char playerSymbol;
    static char computerSymbol;
    static String currentTurn;

    static void toss() {
        Random rand = new Random();
        int result = rand.nextInt(2); // 0 or 1

        if (result == 0) {
            currentTurn = "Player";
            playerSymbol = 'X';
            computerSymbol = 'O';
        } else {
            currentTurn = "Computer";
            computerSymbol = 'X';
            playerSymbol = 'O';
        }

        System.out.println("Toss Result:");
        System.out.println(currentTurn + " plays first!");
        System.out.println("Player Symbol: " + playerSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);
    }

    public static void main(String[] args) {
        toss();
    }
}