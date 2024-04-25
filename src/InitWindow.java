import javax.swing.*;
import java.awt.*;

/**
 * La classe <code>InitWindow</code> est utilisée pour créer la fenêtre d'initialisation du sudoku.
 * Elle représente la fenêtre principale de l'application, où les utilisateurs peuvent interagir avec la grille Sudoku
 * pendant la phase d'initialisation.
 *  
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class InitWindow extends JFrame {
    private InitView initView; // Vue de l'initialisation
    private InitModel initModel; // Modèle de l'initialisation
    private SudokuSolver sudokuSolver; // Solveur de Sudoku

    /**
     * Constructeur de la classe <code>InitWindow</code>.
     * 
     * @param initModel Le modèle d'initialisation à utiliser.
     */
    public InitWindow(InitModel initModel) {
        this.initModel = initModel; // Initialisation du modèle

        setTitle("Initialisation de la grille de Sudoku"); // Définition du titre de la fenêtre
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Fermeture de l'application lors de la fermeture de la fenêtre

        // Initialisation de la vue et du solveur
        sudokuSolver = new SudokuSolver(initModel.getGrid()); // Création du solveur de Sudoku avec la grille initiale
        initView = new InitView(initModel, sudokuSolver); // Création de la vue d'initialisation

        // Ajout de la vue à la fenêtre
        getContentPane().add(initView, BorderLayout.CENTER); // Ajout de la vue au centre de la fenêtre

        pack(); // Ajustement de la taille de la fenêtre pour s'adapter au contenu
        setLocationRelativeTo(null); // Centrage de la fenêtre sur l'écran
    }

    /**
     * Méthode principale pour lancer l'application.
     * 
     * @param args Les arguments de la ligne de commande (non utilisés ici).
     */
    public static void main(String[] args) {
        // Utilisation de SwingUtilities pour assurer que la création de l'interface graphique est effectuée dans l'EDT
        SwingUtilities.invokeLater(() -> {
            InitModel model = new InitModel(); // Création d'un nouveau modèle d'initialisation
            new InitWindow(model).setVisible(true); // Création de la fenêtre d'initialisation et affichage
        });
    }
}
