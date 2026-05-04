public static boolean isDraw(char[][] board) {
    // Loop through all cells
    for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 3; j++) {
            // If any cell is empty, it's not a draw
            if (board[i][j] == ' ') {
                return false;
            }
        }
    }

    // If no empty cells → draw
    return true;
}