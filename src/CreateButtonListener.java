import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Classe pour écouter le bouton de création de grille.
 */
public class CreateButtonListener implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e) {
        // Créer une nouvelle fenêtre avec une grille vide du modèle Sudoku MVC
        MainCreateGrid mainFrame = (MainCreateGrid) SwingUtilities.getWindowAncestor((JButton) e.getSource());
        mainFrame.setVisible(false);
        InitModel model = new InitModel();
        SudokuSolver solver = new SudokuSolver(model.getGrid());
        InitView view = new InitView(model, solver);
        InitController controller = new InitController(model, view, solver);
        InitWindow initWindow = new InitWindow(model);
        initWindow.setVisible(true);
    }
}
