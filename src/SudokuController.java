import javax.swing.*;
import java.awt.event.*;

public class SudokuController {
    private SudokuModel model;
    private SudokuView view;
    private SudokuSolver solver; // Instance de SudokuSolver

    public SudokuController(SudokuModel model, SudokuView view, SudokuSolver solver) { // Prend un SudokuSolver en paramètre
        this.model = model;
        this.view = view;
        this.solver = solver; // Initialise l'instance de SudokuSolver

        // Ajout d'un écouteur de clic de souris à la vue
        view.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int mouseX = e.getX();
                int mouseY = e.getY();
                int clickedRow = (mouseY - view.margin) / view.cellSize;
                int clickedCol = (mouseX - view.margin) / view.cellSize;

                if (isValidPosition(clickedRow, clickedCol)) {
                    model.setLastClickedCell(clickedRow, clickedCol);
                    view.repaint();
                }
            }
        });        

        // Ajout de l'écouteur d'événements pour le bouton "Solve"
        view.addSolveListener(new SolveListener());
    }

    // Méthode pour vérifier la validité de la position de la cellule
    private boolean isValidPosition(int row, int col) {
        return row >= 0 && row < 9 && col >= 0 && col < 9;
    }

    // Classe interne pour gérer l'ajout de nombres incertains
    class AddUncertainListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int row = model.getLastClickedRow();
            int col = model.getLastClickedCol();
            if (isValidPosition(row, col)) {
                int[] values = new int[4];
                for (int i = 0; i < 4; i++) {
                    String input = JOptionPane.showInputDialog("Enter uncertain number " + (i + 1) + " (1-9, 0 to stop):");
                    int value = Integer.parseInt(input);
                    if (value == 0) {
                        break;
                    }
                    if (!view.isValidNumber(value)) {
                        JOptionPane.showMessageDialog(null, "Invalid input! Please enter valid numbers (1-9).");
                        return;
                    }
                    values[i] = value;
                }

                // Ajout des nombres incertains à la case spécifiée
                for (int i = 0; i < 4; i++) {
                    model.getGrid()[row][col] |= (values[i] << (i * 4));
                }
                view.repaint();
            } else {
                JOptionPane.showMessageDialog(null, "Please click on a cell first!");
            }
        }
    }

    // Classe interne pour gérer la résolution du Sudoku
    class SolveListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // Utiliser l'instance de SudokuSolver pour résoudre le Sudoku
            if (solver.solve()) { // Utilise SudokuSolver pour résoudre le Sudoku
                view.repaint();
            } else {
                JOptionPane.showMessageDialog(null, "No solution exists for this Sudoku!");
            }
        }
    }
}