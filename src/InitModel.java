public class InitModel {
    private int[][] grid;
    private int lastClickedRow = -1;
    private int lastClickedCol = -1;

    public InitModel(int[][] grid) {
        this.grid = grid;
    }

    public InitModel() {
        this(new int[9][9]);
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

    public void initGrid(int[][] initialGrid) {
        if (initialGrid.length != 9 || initialGrid[0].length != 9) {
            throw new IllegalArgumentException("Initial grid must be a 9x9 array");
        }
        grid = initialGrid;
    }

    // Méthode pour vérifier si un nombre peut être placé à une position donnée
    public boolean canPlaceNumber(int row, int col, int number) {
        // Vérifier la ligne
        for (int j = 0; j < 9; j++) {
            if (grid[row][j] == number) {
                return false;
            }
        }
        // Vérifier la colonne
        for (int i = 0; i < 9; i++) {
            if (grid[i][col] == number) {
                return false;
            }
        }
        // Vérifier la région
        int regionRowStart = (row / 3) * 3;
        int regionColStart = (col / 3) * 3;
        for (int i = regionRowStart; i < regionRowStart + 3; i++) {
            for (int j = regionColStart; j < regionColStart + 3; j++) {
                if (grid[i][j] == number) {
                    return false;
                }
            }
        }
        return true;
    }
}
