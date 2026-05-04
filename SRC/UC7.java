import java.util.Random;

class UC7 {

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

    // Reusable method from UC6
    public static boolean placeMove(int position, char symbol) {
        if (position >= 1 && position <= 9 && board[position] == ' ') {
            board[position] = symbol;
            return true;
        }
        return false;
    }

    // UC7: Computer random move
    public static void computerMove(char computerSymbol) {
        Random rand = new Random();
        int position;

        // Loop until valid move
        while (true) {
            position = rand.nextInt(9) + 1; // 1–9

            if (placeMove(position, computerSymbol)) {
                System.out.println("Computer placed at position: " + position);
                break;
            }
        }
    }

    public static void main(String[] args) {
        initializeBoard();
        showBoard();

        char computerSymbol = 'O';

        computerMove(computerSymbol);

        showBoard();
    }
}