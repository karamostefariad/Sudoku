/**
 * La classe <code>SudokuSolver</code> est utilisée pour résoudre des grilles de Sudoku.
 * Elle implémente un algorithme de résolution de Sudoku utilisant la technique de la récursivité et du backtracking.
 * 
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class SudokuSolver {
    private int[][] grid; // La grille de Sudoku à résoudre

    /**
     * Constructeur de la classe <code>SudokuSolver</code>.
     * 
     * @param grid La grille de Sudoku à résoudre.
     */
    public SudokuSolver(int[][] grid) {
        this.grid = grid;
    }

    /**
     * Méthode pour résoudre la grille de Sudoku.
     * 
     * @return true si la grille de Sudoku a été résolue avec succès, sinon false.
     */
    public boolean solve() {
        return solveSudoku(0, 0);
    }

    // Méthode récursive pour résoudre la grille de Sudoku
    private boolean solveSudoku(int row, int col) {
        // Vérifie si toutes les lignes ont été parcourues
        if (row == 9) {
            row = 0;
            // Vérifie si toutes les colonnes ont été parcourues
            if (++col == 9)
                return true; // La grille a été entièrement résolue
        }
        // Vérifie si la cellule n'est pas déjà remplie
        if (grid[row][col] != 0)
            return solveSudoku(row + 1, col); // Passe à la cellule suivante

        // Essaie de placer un nombre valide dans la cellule
        for (int num = 1; num <= 9; num++) {
            if (isValidMove(row, col, num)) {
                grid[row][col] = num; // Place le nombre dans la cellule
                // Résout récursivement la grille avec le nombre placé
                if (solveSudoku(row + 1, col))
                    return true; // Si la grille est résolue, retourne true
            }
        }
        grid[row][col] = 0; // Efface la cellule si aucune solution n'a été trouvée
        return false; // Retourne false pour revenir en arrière (backtrack)
    }

    // Méthode pour vérifier si un nombre peut être placé dans une cellule
    private boolean isValidMove(int row, int col, int num) {
        return !usedInRow(row, num) && !usedInColumn(col, num) && !usedInBox(row - row % 3, col - col % 3, num);
    }

    // Méthode pour vérifier si un nombre est déjà utilisé dans une ligne
    private boolean usedInRow(int row, int num) {
        for (int col = 0; col < 9; col++)
            if (grid[row][col] == num)
                return true;
        return false;
    }

    // Méthode pour vérifier si un nombre est déjà utilisé dans une colonne
    private boolean usedInColumn(int col, int num) {
        for (int row = 0; row < 9; row++)
            if (grid[row][col] == num)
                return true;
        return false;
    }

    // Méthode pour vérifier si un nombre est déjà utilisé dans une sous-grille 3x3
    private boolean usedInBox(int boxStartRow, int boxStartCol, int num) {
        for (int row = 0; row < 3; row++)
            for (int col = 0; col < 3; col++)
                if (grid[row + boxStartRow][col + boxStartCol] == num)
                    return true;
        return false;
    }

    /**
     * Méthode pour vérifier si la grille de Sudoku est résolue.
     * 
     * @return true si la grille est entièrement remplie, sinon false.
     */
    public boolean isSolved() {
        // Parcourt toutes les cellules de la grille
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                // Si une cellule est vide, la grille n'est pas résolue
                if (grid[row][col] == 0) {
                    return false;
                }
            }
        }
        // Toutes les cellules sont remplies, la grille est résolue
        return true;
    }
}
