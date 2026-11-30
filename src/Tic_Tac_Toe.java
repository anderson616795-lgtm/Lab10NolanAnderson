import java.util.Scanner;

public class Tic_Tac_Toe {
    private static String[][] board = new String[3][3];

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String player1 = "X";
        String player2 = "O";
        int p1row;
        int p1col;
        int p2row;
        int p2col;
        boolean player1Valid;
        boolean player2Valid;
        boolean gameOver;
        boolean playAgain;


        System.out.println("Hello and welcome to Tic-Tac-Toe!");

        do {
            clearBoard();
            gameOver = false;

            do {

                do {
                    System.out.println("\nPlayer 1:");
                    p1row = InputHelper.getRangedInt(scan, "Enter your move row", 1, 3) - 1;
                    p1col = InputHelper.getRangedInt(scan, "Enter your move col", 1, 3) - 1;

                    if (isValidMove(p1row, p1col)) {
                        board[p1row][p1col] = player1;
                        player1Valid = true;
                    } else {
                        System.out.println("That space is already taken, please try again.");
                        player1Valid = false;
                    }
                } while (!player1Valid);

                displayBoard();

                if (isWin(player1)) {
                    System.out.println("\nPlayer 1 wins");
                    gameOver = true;
                } else if (isTie()) {
                    System.out.println("\nIt's a tie");
                    gameOver = true;
                }

                if (!gameOver) {
                    do {
                        System.out.println("\nPlayer 2:");
                        p2row = InputHelper.getRangedInt(scan, "Enter your move row", 1, 3) - 1;
                        p2col = InputHelper.getRangedInt(scan, "Enter your move col", 1, 3) - 1;

                        if (isValidMove(p2row, p2col)) {
                            board[p2row][p2col] = player2;
                            player2Valid = true;
                        } else {
                            System.out.println("That space is already taken please try again.");
                            player2Valid = false;
                        }
                    } while (!player2Valid);

                    displayBoard();

                    if (isWin(player2)) {
                        System.out.println("\nPlayer 2 wins");
                        gameOver = true;
                    } else if (isTie()) {
                        System.out.println("\nIt's a tie");
                        gameOver = true;
                    }
                }
            } while (!gameOver);

            playAgain = InputHelper.getYNConfirm(scan, "\nWould you like to play again?");

        } while (playAgain);
    }


    private static void clearBoard() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                board[r][c] = "-";
            }
        }
    }

    private static void displayBoard() {
        System.out.println();
        for (int r = 0; r < 3; r++) {
            System.out.println(board[r][0] + "  " + board[r][1] + "  " + board[r][2]);
        }
        System.out.println();
    }

    private static boolean isValidMove(int row, int col) {
        return board[row][col].equals("-");
    }

    private static boolean isWin(String player) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0].equals(player) && board[i][1].equals(player) && board[i][2].equals(player)) return true;
            if (board[0][i].equals(player) && board[1][i].equals(player) && board[2][i].equals(player)) return true;
        }
        if (board[0][0].equals(player) && board[1][1].equals(player) && board[2][2].equals(player)) return true;
        if (board[0][2].equals(player) && board[1][1].equals(player) && board[2][0].equals(player)) return true;

        return false;
    }

    private static boolean isTie() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (board[r][c].equals("-")) {
                    return false;
                }
            }
        }
        return true;
    }
}
