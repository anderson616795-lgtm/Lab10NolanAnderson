import java.util.Scanner;

public class InputHelper {

    public static String getNonZeroLengthString(Scanner scan, String prompt) {
        while (true) {
            System.out.print(prompt + " ");
            String input = scan.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Please enter a valid string.");
        }
    }

    public static int getInt(Scanner scan, String prompt) {
        while (true) {
            System.out.print(prompt + " ");
            if (scan.hasNextInt()) {
                int result = scan.nextInt();
                scan.nextLine();
                return result;
            }
            scan.nextLine();
            System.out.println("Please enter a valid value");
        }
    }

    public static double getDouble(Scanner scan, String prompt) {
        while (true) {
            System.out.print(prompt + " ");
            if (scan.hasNextDouble()) {
                double result = scan.nextDouble();
                scan.nextLine();
                return result;
            }
            scan.nextLine();
            System.out.println("Please enter valid input.");
        }
    }

    public static int getRangedInt(Scanner scan, String prompt, int min, int max) {
        while (true) {
            int value = getInt(scan, prompt + " [" + min + " - " + max + "]:");
            if (value >= min && value <= max) {
                return value;
            }
            System.out.println("Error: Input is out of range.");
        }
    }

    public static double getRangedDouble(Scanner scan, String prompt, double min, double max) {
        while (true) {
            double value = getDouble(scan, prompt + " [" + min + " - " + max + "]:");
            if (value >= min && value <= max) {
                return value;
            }
            System.out.println("Error: Input is out of range.");
        }
    }

    public static int getPositiveNonZeroInt(Scanner scan, String prompt) {
        while (true) {
            int value = getInt(scan, prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("Error: Input must be greater than 0.");
        }
    }

    public static boolean getYNConfirm(Scanner scan, String prompt) {
        while (true) {
            System.out.print(prompt + " [Y/N]: ");
            String input = scan.nextLine().trim();

            if (input.equalsIgnoreCase("y")) return true;
            if (input.equalsIgnoreCase("n")) return false;

            System.out.println("Error: You must enter 'Y' or 'N'.");
        }
    }
    private static String[][] board = new String[3][3];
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