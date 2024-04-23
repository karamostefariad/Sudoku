import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

/**
 * Classe pour écouter le bouton "Solve" dans la vue SudokuView.
 */
public class SolveListener implements ActionListener {
    private InitModel model;
    private SudokuView view;
    private SudokuSolver solver;

    public SolveListener(InitModel model, SudokuView view, SudokuSolver solver) {
        this.model = model;
        this.view = view;
        this.solver = solver;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Vérifier si toutes les cases sont remplies
        if (allCellsFilled()) {
            // Utiliser l'instance de SudokuSolver pour résoudre le Sudoku
            if (solver.solve()) {
                view.repaint();
            } else {
                JOptionPane.showMessageDialog(null, "No solution exists for this Sudoku!");
            }
            // Vérifier si le Sudoku est résolu
            if (allCellsFilled() && solver.isSolved()) {
                JOptionPane.showMessageDialog(null, "Congratulations! Sudoku solved!");
                model.stopTimer(); // Arrêter le timer
            }
        } else {
            JOptionPane.showMessageDialog(null, "Please fill all cells before solving!");
        }
    }
    // Méthode pour vérifier si toutes les cases sont remplies
    private boolean allCellsFilled() {
        int[][] grid = model.getGrid();
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (grid[i][j] == 0) {
                    return false;
                }
            }
        }
        return true;
    }
}
