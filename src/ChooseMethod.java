import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ChooseMethod extends JFrame {
    private JButton manualButton;
    private JButton autoButton;
    private InitModel initModel;

    public ChooseMethod(InitModel initModel) {
        this.initModel = initModel;

        setTitle("Choose Method");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new GridLayout(2, 1));

        manualButton = new JButton("Manual Solve");
        manualButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Créer une nouvelle fenêtre avec une grille vide du modèle Sudoku MVC
                setVisible(false);
                SudokuSolver solver = new SudokuSolver(initModel.getGrid());
                SudokuView view = new SudokuView(initModel, solver);
                SudokuController controller = new SudokuController(initModel, view, solver);
                SudokuWindow sudokuWindow = new SudokuWindow(initModel);
                sudokuWindow.setVisible(true);
            }
        });
        mainPanel.add(manualButton);

        autoButton = new JButton("Auto Solve");
        autoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Résoudre automatiquement le Sudoku et mesurer le temps
                long startTime = System.nanoTime();
                boolean solved = initModel.solveAutomatically();
                long endTime = System.nanoTime();
                long elapsedTime = (endTime - startTime) / 1_000_000; // Convertir en millisecondes

                if (solved) {
                    JOptionPane.showMessageDialog(null, "Sudoku solved in " + elapsedTime + " milliseconds");
                    // Ouvrir la fenêtre avec la grille résolue
                    setVisible(false);
                    SolvedGrid solvedGrid = new SolvedGrid(initModel);
                    solvedGrid.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "No solution found");
                }
            }
        });
        mainPanel.add(autoButton);

        add(mainPanel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ChooseMethod(new InitModel()));
    }
}
