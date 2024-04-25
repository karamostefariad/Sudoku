import javax.swing.*;
import java.awt.*;

/**
 * La classe <code>SolvedGrid</code> est utilisée pour afficher une grille de Sudoku résolue.
 * Elle crée une fenêtre qui affiche la grille de Sudoku résolue à partir du modèle d'initialisation fourni.
 *  
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class SolvedGrid extends JFrame {
    private InitModel initModel; // Le modèle d'initialisation associé à l'instance de la classe

    /**
     * Constructeur de la classe <code>SolvedGrid</code>.
     * 
     * @param initModel Le modèle d'initialisation contenant la grille de Sudoku résolue.
     */
    public SolvedGrid(InitModel initModel) {
        this.initModel = initModel;

        setTitle("Sudoku résolu"); // Définition du titre de la fenêtre
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Fermeture de l'application lors de la fermeture de la fenêtre

        JPanel mainPanel = new JPanel(new BorderLayout()); // Création d'un panneau principal avec un BorderLayout

        SudokuSolver solver = new SudokuSolver(initModel.getGrid()); // Création d'une instance de SudokuSolver avec la grille résolue
        SudokuView view = new SudokuView(initModel, solver); // Création d'une vue Sudoku avec le modèle d'initialisation et le solveur

        mainPanel.add(view, BorderLayout.CENTER); // Ajout de la vue Sudoku au centre du panneau principal

        add(mainPanel); // Ajout du panneau principal à la fenêtre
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
            InitModel model = new InitModel(); // Création d'un modèle d'initialisation (adapter selon les besoins)
            SolvedGrid solvedGrid = new SolvedGrid(model); // Création d'une instance de la classe SolvedGrid
            solvedGrid.setVisible(true); // Rendre la fenêtre visible
        });
    }
}
