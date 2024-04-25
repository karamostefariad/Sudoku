import javax.swing.*;
import java.awt.*;

/**
 * La classe <code>SudokuWindow</code> représente la fenêtre principale de l'application Sudoku.
 * Cette fenêtre affiche la grille Sudoku et permet à l'utilisateur d'interagir avec elle.
 * 
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class SudokuWindow extends JFrame {
    private SudokuView sudokuView; // Vue de la grille Sudoku
    private InitModel initModel; // Modèle initial de la grille Sudoku
    private SudokuSolver sudokuSolver; // Solveur Sudoku

    /**
     * Constructeur de la classe <code>SudokuWindow</code>.
     * Initialise la fenêtre principale avec un objet InitModel.
     * 
     * @param initModel Le modèle initial de la grille Sudoku.
     */
    public SudokuWindow(InitModel initModel) {
        this.initModel = initModel;

        setTitle("Grille de Sudoku"); // Titre de la fenêtre
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Fermeture de l'application lors de la fermeture de la fenêtre

        // Initialisation de la vue et du solveur
        sudokuSolver = new SudokuSolver(initModel.getGrid());
        sudokuView = new SudokuView(initModel, sudokuSolver);

        // Ajout de la vue à la fenêtre
        getContentPane().add(sudokuView, BorderLayout.CENTER);

        pack(); // Ajustement de la taille de la fenêtre pour s'adapter au contenu
        setLocationRelativeTo(null); // Centrage de la fenêtre sur l'écran
    }

    /**
     * Méthode principale pour lancer l'application Sudoku.
     * 
     * @param args Les arguments de la ligne de commande (non utilisés ici).
     */
    public static void main(String[] args) {
        // Utilisation de SwingUtilities pour assurer que la création de l'interface graphique est effectuée dans l'EDT
        SwingUtilities.invokeLater(() -> {
            InitModel model = new InitModel(); // Création d'un nouveau modèle initial
            SudokuWindow window = new SudokuWindow(model); // Création de la fenêtre principale avec le modèle initial
            window.setVisible(true); // Rendre la fenêtre visible
        });
    }
}
