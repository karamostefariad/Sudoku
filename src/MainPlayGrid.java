import javax.swing.*;

/**
 * La classe <code>MainPlayGrid</code> est utilisée pour afficher une fenêtre permettant de charger une grille de Sudoku à partir d'un fichier.
 *  
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class MainPlayGrid extends JFrame {
    private InitModel initModel; // Le modèle d'initialisation pour stocker la grille de Sudoku chargée

    /**
     * Constructeur de la classe <code>MainPlayGrid</code>.
     * Initialise et affiche la fenêtre pour charger une grille de Sudoku.
     */
    public MainPlayGrid() {
        setTitle("Charger la grille"); // Définition du titre de la fenêtre
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Fermeture de l'application lors de la fermeture de la fenêtre

        initModel = new InitModel(); // Initialisation du modèle d'initialisation pour stocker la grille de Sudoku

        // Exécution de l'importation de la grille à partir d'un fichier
        SwingUtilities.invokeLater(this::importGridFromFile);
    }

    /**
     * Méthode privée pour importer la grille à partir d'un fichier.
     */
    private void importGridFromFile() {
        // Création d'une instance de GridImporter en lui passant initModel et cette fenêtre
        GridImporter gridImporter = new GridImporter(initModel, this);
        gridImporter.importGridFromFile(); // Appel de la méthode pour importer la grille à partir du fichier
    }

    /**
     * Méthode principale pour lancer l'application.
     * 
     * @param args Les arguments de la ligne de commande (non utilisés ici).
     */
    public static void main(String[] args) {
        // Utilisation de SwingUtilities pour assurer que la création de l'interface graphique est effectuée dans l'EDT
        SwingUtilities.invokeLater(MainPlayGrid::new);
    }
}
