import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * La classe <code>ManualButtonListener</code> est un écouteur d'événements pour le bouton "Méthode Manuelle".
 * Elle permet de réagir aux clics sur ce bouton en créant une nouvelle fenêtre avec une grille vide du modèle Sudoku MVC.
 * 
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class ManualButtonListener implements ActionListener {
    private InitModel initModel; // Le modèle d'initialisation utilisé pour créer la grille vide

    /**
     * Constructeur de la classe <code>ManualButtonListener</code>.
     * 
     * @param initModel Le modèle d'initialisation pour créer la grille vide.
     */
    public ManualButtonListener(InitModel initModel) {
        this.initModel = initModel;
    }

    /**
     * Méthode invoquée lorsqu'un événement d'action est déclenché par le bouton "Méthode Manuelle".
     * Cette méthode crée une nouvelle fenêtre avec une grille vide du modèle Sudoku MVC.
     * 
     * @param e L'événement d'action qui a été déclenché.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        // Création d'une nouvelle fenêtre Sudoku avec une grille vide
        SudokuSolver solver = new SudokuSolver(initModel.getGrid());
        SudokuView view = new SudokuView(initModel, solver);
        SudokuController controller = new SudokuController(initModel, view, solver);
        SudokuWindow sudokuWindow = new SudokuWindow(initModel);
        sudokuWindow.setVisible(true);
    }
}
