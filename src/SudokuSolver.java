public class SudokuSolver {
    private int[][] grid;

    public SudokuSolver(int[][] grid) {
        this.grid = grid;
    }

    public boolean solve() {
        return solveSudoku(0, 0);
    }

    private boolean solveSudoku(int row, int col) {
        if (row == 9) {
            row = 0;
            if (++col == 9)
                return true;
        }
        if (grid[row][col] != 0)
            return solveSudoku(row + 1, col);

        for (int num = 1; num <= 9; num++) {
            if (isValidMove(row, col, num)) {
                grid[row][col] = num;
                if (solveSudoku(row + 1, col))
                    return true;
            }
        }
        grid[row][col] = 0;
        return false;
    }

    private boolean isValidMove(int row, int col, int num) {
        return !usedInRow(row, num) && !usedInColumn(col, num) && !usedInBox(row - row % 3, col - col % 3, num);
    }

    private boolean usedInRow(int row, int num) {
        for (int col = 0; col < 9; col++)
            if (grid[row][col] == num)
                return true;
        return false;
    }

    private boolean usedInColumn(int col, int num) {
        for (int row = 0; row < 9; row++)
            if (grid[row][col] == num)
                return true;
        return false;
    }

    private boolean usedInBox(int boxStartRow, int boxStartCol, int num) {
        for (int row = 0; row < 3; row++)
            for (int col = 0; col < 3; col++)
                if (grid[row + boxStartRow][col + boxStartCol] == num)
                    return true;
        return false;
    }

    public boolean isSolved() {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (grid[row][col] == 0) {
                    return false; // Si une case est vide, le solver n'est pas activé.
                }
            }
        }
        return true; // Toutes les cases sont remplies, le solver est activé.
    }
}
