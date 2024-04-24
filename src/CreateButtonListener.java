import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * La classe <code>CreateButtonListener</code> définit un écouteur pour le bouton de création de grille.
 * Lorsque le bouton est cliqué, cet écouteur crée une nouvelle fenêtre avec une grille vide du modèle Sudoku MVC.
 * 
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class CreateButtonListener implements ActionListener {

    /**
     * Méthode invoquée lorsque le bouton est cliqué.
     * 
     * @param e L'événement d'action qui a été déclenché.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        // Obtenir la fenêtre principale à partir du bouton cliqué
        MainCreateGrid mainFrame = (MainCreateGrid) SwingUtilities.getWindowAncestor((JButton) e.getSource());
        // Rendre la fenêtre principale invisible
        mainFrame.setVisible(false);

        // Création du modèle, du solveur et de la vue pour le Sudoku
        InitModel model = new InitModel();
        SudokuSolver solver = new SudokuSolver(model.getGrid());
        InitView view = new InitView(model, solver);

        // Création du contrôleur et de la fenêtre initiale
        InitController controller = new InitController(model, view, solver);
        InitWindow initWindow = new InitWindow(model);
        initWindow.setVisible(true);
    }
}
