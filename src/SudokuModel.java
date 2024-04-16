public class SudokuModel {
    private int[][] grid;
    private int lastClickedRow = -1;
    private int lastClickedCol = -1;

    // Initialisation de la grille avec des zéros
    public SudokuModel() {
        grid = new int[9][9];
        initializeGrid();
    }

    // Méthode pour définir la grille avec une nouvelle valeur
    public void setGrid(int[][] newGrid) {
        if (newGrid.length == 9 && newGrid[0].length == 9) {
            grid = newGrid;
        } else {
            throw new IllegalArgumentException("Invalid grid dimensions!");
        }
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