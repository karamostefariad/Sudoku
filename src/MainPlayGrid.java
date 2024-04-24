import javax.swing.*;

/**
 * La classe <code>MainPlayGrid</code> est utilisée pour afficher une fenêtre permettant de charger une grille de Sudoku à partir d'un fichier.
 *  
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class MainPlayGrid extends JFrame {
    private InitModel initModel;

    public MainPlayGrid() {
        setTitle("Charger la grille");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initModel = new InitModel();

        SwingUtilities.invokeLater(this::importGridFromFile);
    }

    private void importGridFromFile() {
        // Créer une instance de GridImporter en lui passant initModel
        GridImporter gridImporter = new GridImporter(initModel, this);
        gridImporter.importGridFromFile();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainPlayGrid::new);
    }
}
