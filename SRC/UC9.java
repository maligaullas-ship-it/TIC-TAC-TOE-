class UC9 {

    static char[] board = new char[10];

    // Initialize board
    public static void initializeBoard() {
        for (int i = 1; i <= 9; i++) {
            board[i] = ' ';
        }
    }

    // UC9: Check Winning Condition
    public static boolean checkWin(char symbol) {

        // Rows
        if (board[1] == symbol && board[2] == symbol && board[3] == symbol)
            return true;

        if (board[4] == symbol && board[5] == symbol && board[6] == symbol)
            return true;

        if (board[7] == symbol && board[8] == symbol && board[9] == symbol)
            return true;

        // Columns
        if (board[1] == symbol && board[4] == symbol && board[7] == symbol)
            return true;

        if (board[2] == symbol && board[5] == symbol && board[8] == symbol)
            return true;

        if (board[3] == symbol && board[6] == symbol && board[9] == symbol)
            return true;

        // Diagonals
        if (board[1] == symbol && board[5] == symbol && board[9] == symbol)
            return true;

        if (board[3] == symbol && board[5] == symbol && board[7] == symbol)
            return true;

        return false;
    }

    // Display board (for testing)
    public static void showBoard() {
        System.out.println(board[1] + " | " + board[2] + " | " + board[3]);
        System.out.println("--+---+--");
        System.out.println(board[4] + " | " + board[5] + " | " + board[6]);
        System.out.println("--+---+--");
        System.out.println(board[7] + " | " + board[8] + " | " + board[9]);
    }

    public static void main(String[] args) {

        initializeBoard();

        // Sample test (X wins)
        board[1] = 'X';
        board[2] = 'X';
        board[3] = 'X';

        showBoard();

        if (checkWin('X')) {
            System.out.println("X wins!");
        } else {
            System.out.println("No winner yet.");
        }
    }
}