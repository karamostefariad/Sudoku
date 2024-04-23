import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Classe pour écouter le bouton "Méthode Manuelle".
 */
public class ManualButtonListener implements ActionListener {
    private InitModel initModel;

    public ManualButtonListener(InitModel initModel) {
        this.initModel = initModel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Créer une nouvelle fenêtre avec une grille vide du modèle Sudoku MVC
        SudokuSolver solver = new SudokuSolver(initModel.getGrid());
        SudokuView view = new SudokuView(initModel, solver);
        SudokuController controller = new SudokuController(initModel, view, solver);
        SudokuWindow sudokuWindow = new SudokuWindow(initModel);
        sudokuWindow.setVisible(true);
    }
}
