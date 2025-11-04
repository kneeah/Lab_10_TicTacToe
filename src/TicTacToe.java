import java.util.Scanner;

public class TicTacToe {
    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String[][] board = new String[ROWS][COLS];

    public static void main(String[] args) {
        Scanner pipe = new Scanner(System.in);
        boolean playAgain = true;

        System.out.println("Welcome to Tic Tac Toe!");

        while (playAgain) {
            clearBoard();

            String currentPlayer = "X";
            int moveCount = 0;
            boolean gameOver = false;

            while (!gameOver) {
                display();

                System.out.println("\nPlayer " + currentPlayer + "'s turn");
                int rowMove = SafeInput.getRangedInt(pipe, "Enter row", 1, 3);
                int colMove = SafeInput.getRangedInt(pipe, "Enter column", 1, 3);

                int row = rowMove - 1;
                int col = colMove - 1;

                while (!isValidMove(row, col)) {
                    System.out.println("\nInvalid move! That space is already taken.");
                    display();
                    rowMove = SafeInput.getRangedInt(pipe, "Enter row", 1, 3);
                    colMove = SafeInput.getRangedInt(pipe, "Enter column", 1, 3);
                    row = rowMove - 1;
                    col = colMove - 1;
                }

                board[row][col] = currentPlayer;
                moveCount++;

                if (moveCount >= 5) {
                    if (isWin(currentPlayer)) {
                        display();
                        System.out.println("\n*** Player " + currentPlayer + " wins! ***");
                        gameOver = true;
                    }
                }

                if (!gameOver && moveCount == 9) {
                    display();
                    System.out.println("\n*** It's a tie! ***");
                    gameOver = true;
                }

                if (!gameOver && moveCount >= 7 && moveCount < 9) {
                    if (isTie()) {
                        display();
                        System.out.println("\n*** It's an early tie!***");
                        gameOver = true;
                    }
                }

                if (!gameOver) {
                    currentPlayer = currentPlayer.equals("X") ? "O" : "X";
                }
            }

            playAgain = SafeInput.getYNConfirm(pipe, "Would you like to play again?");
        }

        System.out.println("\nThanks for playing!");
        pipe.close();
    }

    private static void clearBoard() {
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                board[row][col] = " ";
            }
        }
    }

    private static void display() {
        System.out.println("\nCurrent Board:");
        System.out.println("  1   2   3");
        for (int row = 0; row < ROWS; row++) {
            System.out.print((row + 1) + " ");
            for (int col = 0; col < COLS; col++) {
                System.out.print(board[row][col]);
                if (col < COLS - 1) {
                    System.out.print(" | ");
                }
            }
            System.out.println();
            if (row < ROWS - 1) {
                System.out.println("  -----------");
            }
        }
    }

    /**
     * Checks if a move at the given position is valid
     * @param row the row index (0-2)
     * @param col the column index (0-2)
     * @return true if the space is empty, false otherwise
     */
    private static boolean isValidMove(int row, int col) {
        return board[row][col].equals(" ");
    }

    /**
     * Checks if the specified player has won
     * @param player "X" or "O"
     * @return true if the player has won
     */
    private static boolean isWin(String player) {
        return isRowWin(player) || isColWin(player) || isDiagonalWin(player);
    }

    /**
     * Checks for a row win
     * @param player "X" or "O"
     * @return true if player has three in a row
     */
    private static boolean isRowWin(String player) {
        for (int row = 0; row < ROWS; row++) {
            if (board[row][0].equals(player) &&
                    board[row][1].equals(player) &&
                    board[row][2].equals(player)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks for a column win
     * @param player "X" or "O"
     * @return true if player has three in a column
     */
    private static boolean isColWin(String player) {
        for (int col = 0; col < COLS; col++) {
            if (board[0][col].equals(player) &&
                    board[1][col].equals(player) &&
                    board[2][col].equals(player)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks for a diagonal win
     * @param player "X" or "O"
     * @return true if player has three diagonally
     */
    private static boolean isDiagonalWin(String player) {

        if (board[0][0].equals(player) &&
                board[1][1].equals(player) &&
                board[2][2].equals(player)) {
            return true;
        }


        if (board[0][2].equals(player) &&
                board[1][1].equals(player) &&
                board[2][0].equals(player)) {
            return true;
        }

        return false;
    }

    /**
     * Checks for a tie condition
     * A tie occurs when:
     * 1. The board is full (all 9 spaces filled), OR
     * 2. All 8 win vectors are blocked (each has both X and O)
     * @return true if the game is tied
     */
    private static boolean isTie() {

        boolean boardFull = true;
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                if (board[row][col].equals(" ")) {
                    boardFull = false;
                    break;
                }
            }
            if (!boardFull) break;
        }

        if (boardFull) {
            return true;
        }

        int blockedVectors = 0;

        for (int row = 0; row < ROWS; row++) {
            boolean hasX = false;
            boolean hasO = false;
            for (int col = 0; col < COLS; col++) {
                if (board[row][col].equals("X")) hasX = true;
                if (board[row][col].equals("O")) hasO = true;
            }
            if (hasX && hasO) blockedVectors++;
        }

        for (int col = 0; col < COLS; col++) {
            boolean hasX = false;
            boolean hasO = false;
            for (int row = 0; row < ROWS; row++) {
                if (board[row][col].equals("X")) hasX = true;
                if (board[row][col].equals("O")) hasO = true;
            }
            if (hasX && hasO) blockedVectors++;
        }

        boolean hasX = false;
        boolean hasO = false;
        for (int i = 0; i < ROWS; i++) {
            if (board[i][i].equals("X")) hasX = true;
            if (board[i][i].equals("O")) hasO = true;
        }
        if (hasX && hasO) blockedVectors++;


        hasX = false;
        hasO = false;
        for (int i = 0; i < ROWS; i++) {
            if (board[i][COLS - 1 - i].equals("X")) hasX = true;
            if (board[i][COLS - 1 - i].equals("O")) hasO = true;
        }
        if (hasX && hasO) blockedVectors++;

        return blockedVectors == 8;
    }
}