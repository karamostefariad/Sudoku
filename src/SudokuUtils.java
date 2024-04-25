/**
 * La classe <code>SudokuUtils</code> fournit des méthodes utilitaires pour le Sudoku.
 * 
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class SudokuUtils {

    /**
     * Vérifie si la position de la cellule est valide dans une grille de Sudoku (9x9).
     * 
     * @param row La ligne de la cellule.
     * @param col La colonne de la cellule.
     * @return true si la position est valide, sinon false.
     */
    public static boolean isValidPosition(int row, int col) {
        return row >= 0 && row < 9 && col >= 0 && col < 9;
    }

    /**
     * Vérifie si le nombre donné est valide pour une cellule de Sudoku.
     * 
     * @param value Le nombre à vérifier.
     * @return true si le nombre est compris entre 1 et 9 (inclus), sinon false.
     */
    public static boolean isValidNumber(int value) {
        return value >= 1 && value <= 9;
    }
}
