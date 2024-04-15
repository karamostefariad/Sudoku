public class InitModel {
    private int[][] grid;
    private int lastClickedRow = -1;
    private int lastClickedCol = -1;

    // Constructeur pour initialiser avec une grille donnée
    public InitModel(int[][] grid) {
        this.grid = grid;
    }

    // Constructeur par défaut pour une grille vide
    public InitModel() {
        this(new int[9][9]);
    }

    // Méthodes getters et setters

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

    // Méthode pour initialiser la grille avec une configuration donnée
    public void initGrid(int[][] initialGrid) {
        if (initialGrid.length != 9 || initialGrid[0].length != 9) {
            throw new IllegalArgumentException("Initial grid must be a 9x9 array");
        }
        grid = initialGrid;
    }
}