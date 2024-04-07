public class SudokuModel {
    private int[][] grid;
    private int lastClickedRow = -1;
    private int lastClickedCol = -1;
    private final int[][] initialGrid = {
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9}
    };

    public SudokuModel() {
        this.grid = new int[9][9];
        initializeGrid();
    }

    // Méthode pour initialiser la grille avec des zéros
    public void initializeGrid() {
        // Remplit la grille avec des zéros
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                grid[i][j] = 0;
            }
        }
    }

    public int[][] getGrid() {
        return grid;
    }

    public int getLastClickedRow() {
        return lastClickedRow;
    }

    public int getLastClickedCol() {
        return lastClickedCol;
    }

    public void setLastClickedCell(int row, int col) {
        lastClickedRow = row;
        lastClickedCol = col;
    }

    /*public void initializeGrid() {
        // Copy the initialized values into the main grid
        for (int i = 0; i < 9; i++) {
            System.arraycopy(initialGrid[i], 0, grid[i], 0, 9);
        }
    }*/
}