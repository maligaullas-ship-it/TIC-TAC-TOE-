import java.util.Scanner;
import java.util.Random;

class UC8 {

    static char[] board = new char[10];

    // Initialize board
    public static void initializeBoard() {
        for (int i = 1; i <= 9; i++) {
            board[i] = ' ';
        }
    }

    // Display board
    public static void showBoard() {
        System.out.println(board[1] + " | " + board[2] + " | " + board[3]);
        System.out.println("--+---+--");
        System.out.println(board[4] + " | " + board[5] + " | " + board[6]);
        System.out.println("--+---+--");
        System.out.println(board[7] + " | " + board[8] + " | " + board[9]);
    }

    // Place move (reuse)
    public static boolean placeMove(int position, char symbol) {
        if (position >= 1 && position <= 9 && board[position] == ' ') {
            board[position] = symbol;
            return true;
        }
        return false;
    }

    // Check win
    public static boolean checkWin(char symbol) {
        return (board[1] == symbol && board[2] == symbol && board[3] == symbol) ||
                (board[4] == symbol && board[5] == symbol && board[6] == symbol) ||
                (board[7] == symbol && board[8] == symbol && board[9] == symbol) ||
                (board[1] == symbol && board[4] == symbol && board[7] == symbol) ||
                (board[2] == symbol && board[5] == symbol && board[8] == symbol) ||
                (board[3] == symbol && board[6] == symbol && board[9] == symbol) ||
                (board[1] == symbol && board[5] == symbol && board[9] == symbol) ||
                (board[3] == symbol && board[5] == symbol && board[7] == symbol);
    }

    // Check draw
    public static boolean checkDraw() {
        for (int i = 1; i <= 9; i++) {
            if (board[i] == ' ') return false;
        }
        return true;
    }

    // Computer move
    public static void computerMove(char symbol) {
        Random rand = new Random();
        int pos;

        while (true) {
            pos = rand.nextInt(9) + 1;
            if (placeMove(pos, symbol)) {
                System.out.println("Computer chose position: " + pos);
                break;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        initializeBoard();

        char currentPlayer = 'X'; // X = Human, O = Computer
        boolean gameRunning = true;

        while (gameRunning) {
            showBoard();

            if (currentPlayer == 'X') {
                // Human move
                System.out.print("Enter position (1-9): ");
                int pos = sc.nextInt();

                if (!placeMove(pos, currentPlayer)) {
                    System.out.println("Invalid move! Try again.");
                    continue; // retry same player
                }
            } else {
                // Computer move
                computerMove(currentPlayer);
            }

            // Check win
            if (checkWin(currentPlayer)) {
                showBoard();
                if (currentPlayer == 'X') {
                    System.out.println("Player wins!");
                } else {
                    System.out.println("Computer wins!");
                }
                break;
            }

            // Check draw
            if (checkDraw()) {
                showBoard();
                System.out.println("Game is a Draw!");
                break;
            }

            // Switch turn
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }
    }
}