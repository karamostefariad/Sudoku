public class SudokuUtils {

    /**
     * Méthode pour vérifier la validité de la position de la cellule
     * @param row
     * @param col
     * @return
     */
    public static boolean isValidPosition(int row, int col) {
        return row >= 0 && row < 9 && col >= 0 && col < 9;
    }

    /**
     * Méthode pour vérifier la validité du nombre entré
     * @param value
     * @return
     */
    public static boolean isValidNumber(int value) {
        return value >= 1 && value <= 9;
    }
}
