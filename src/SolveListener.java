import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

/**
 * La classe <code>SolveListener</code> est utilisée pour écouter le bouton "Solve" dans la vue SudokuView.
 * Elle permet de déclencher la résolution du Sudoku lorsque le bouton "Solve" est cliqué.
 * 
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class SolveListener implements ActionListener {
    private InitModel model; // Le modèle d'initialisation associé à l'écouteur
    private SudokuView view; // La vue SudokuView associée à l'écouteur
    private SudokuSolver solver; // Le solveur Sudoku associé à l'écouteur

    /**
     * Constructeur de la classe <code>SolveListener</code>.
     * 
     * @param model Le modèle d'initialisation du Sudoku.
     * @param view La vue SudokuView où le bouton "Solve" est situé.
     * @param solver Le solveur Sudoku utilisé pour résoudre le Sudoku.
     */
    public SolveListener(InitModel model, SudokuView view, SudokuSolver solver) {
        this.model = model;
        this.view = view;
        this.solver = solver;
    }

    /**
     * Méthode invoquée lorsqu'un événement d'action est déclenché par le bouton "Solve".
     * Cette méthode vérifie si toutes les cases sont remplies, puis utilise le solveur Sudoku pour résoudre le Sudoku.
     * Si le Sudoku est résolu avec succès, la vue est mise à jour et un message de félicitations est affiché.
     * Sinon, un message d'avertissement est affiché.
     * 
     * @param e L'événement d'action qui a été déclenché.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        // Vérifier si toutes les cases sont remplies
        if (allCellsFilled()) {
            // Utiliser l'instance de SudokuSolver pour résoudre le Sudoku
            if (solver.solve()) {
                view.repaint(); // Rafraîchir la vue après la résolution
            } else {
                JOptionPane.showMessageDialog(null, "Pas de solutions existantes pour ce Sudoku!", "Avertissement", JOptionPane.WARNING_MESSAGE);
            }
            // Vérifier si le Sudoku est résolu
            if (allCellsFilled() && solver.isSolved()) {
                JOptionPane.showMessageDialog(null, "Félicitations! Le Sudoku a été résolu!", "Sudoku Résolu", JOptionPane.INFORMATION_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(null, "Veuillez remplir toutes les cases!", "Avertissement", JOptionPane.WARNING_MESSAGE);
        }
    }

    /**
     * Méthode pour vérifier si toutes les cases de la grille sont remplies.
     * 
     * @return true si toutes les cases sont remplies, sinon false.
     */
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
