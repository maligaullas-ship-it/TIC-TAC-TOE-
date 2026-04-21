public class UC5 {

    static boolean isValidMove(char[][] board, int row, int col) {

        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        if (board[row][col] == '-') {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        char[][] board = {
                {'X', '-', 'O'},
                {'-', '-', '-'},
                {'O', '-', 'X'}
        };

        int row = 1;
        int col = 1;

        if (isValidMove(board, row, col)) {
            System.out.println("Valid move! You can place your mark.");
        } else {
            System.out.println("Invalid move! Try again.");
        }
    }
}