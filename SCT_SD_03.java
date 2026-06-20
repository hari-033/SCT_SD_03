import java.util.Scanner;
public class SudokuSolver {
    private static final int SIZE = 9;
    public static void printBoard(int[][] board) {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                System.out.print(board[row][col] + " ");
            }
            System.out.println();
        }
    }
    public static boolean isValidMove(int[][] board, int row, int col, int number) {
        for (int i = 0; i < SIZE; i++) {
            if (board[row][i] == number) {
                return false;
            }
        }
        for (int i = 0; i < SIZE; i++) {
            if (board[i][col] == number) {
                return false;
            }
        }
        int boxRow = row - row % 3;
        int boxCol = col - col % 3;
        for (int i = boxRow; i < boxRow + 3; i++) {
            for (int j = boxCol; j < boxCol + 3; j++) {
                if (board[i][j] == number) {
                    return false;
                }
            }
        }
        return true;
    }
    public static boolean solveSudoku(int[][] board) {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (board[row][col] == 0) {
                    for (int number = 1; number <= 9; number++) {
                        if (isValidMove(board, row, col, number)) {
                            board[row][col] = number;
                            if (solveSudoku(board)) {
                                return true;
                            }
                            board[row][col] = 0;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] sudokuBoard = new int[SIZE][SIZE];
        System.out.println("Enter Sudoku puzzle (- for empty cells):");
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                String value = scanner.next();
                if (value.equals("-")) {
                    sudokuBoard[i][j] = 0;
                } else {
                    sudokuBoard[i][j] = Integer.parseInt(value);
                }
            }
        }
        System.out.println("\nOriginal Sudoku:");
        printBoard(sudokuBoard);
        if (solveSudoku(sudokuBoard)) {

            System.out.println("\nSolved Sudoku:");
            printBoard(sudokuBoard);

        } else {
            System.out.println("\nNo solution exists.");
        }

        scanner.close();
    }
}