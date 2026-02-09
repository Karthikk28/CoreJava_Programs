package Matrix;
import java.util.*;
public class SudokuValidator {

    public static boolean ValidSudoku(int[][] board) {

        for (int i = 0; i < 9; i++) {

            HashSet<Integer> rowSet = new HashSet<>();
            HashSet<Integer> colSet = new HashSet<>();

            for (int j = 0; j < 9; j++) {

                int rowVal = board[i][j];
                int colVal = board[j][i];

                if (rowVal < 1 || rowVal > 9 || rowSet.contains(rowVal)) 
                    return false;
                rowSet.add(rowVal);

                if (colVal < 1 || colVal > 9 || colSet.contains(colVal)) 
                    return false;
                colSet.add(colVal);
            }
        }

        for (int boxRow = 0; boxRow < 9; boxRow += 3) {
            for (int boxCol = 0; boxCol < 9; boxCol += 3) {

                HashSet<Integer> boxSet = new HashSet<>();

                for (int r = boxRow; r < boxRow + 3; r++) {
                    for (int c = boxCol; c < boxCol + 3; c++) {

                        int val = board[r][c];

                        if (val < 1 || val > 9 || boxSet.contains(val))
                            return false;

                        boxSet.add(val);
                    }
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[][] sudoku = new int[9][9];

        System.out.println("Enter 9x9 Sudoku values:");

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                sudoku[i][j] = sc.nextInt();
            }
        }

        sc.close();

        if (ValidSudoku(sudoku))
            System.out.println("Sudoku Valid!");
        else
            System.out.println("Invalid Sudoku!");
    }
}
