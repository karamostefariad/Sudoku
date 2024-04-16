/*import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ChooseMethod extends JFrame {
    private JButton importButton;
    private JButton manualButton;
    private JButton autoButton;

    public ChooseMethod(int[][] grid) {
        setTitle("Choose Method");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new GridLayout(3, 1));

        importButton = new JButton("Import File");
        importButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Utiliser la classe SaveGrid pour importer la grille à partir du fichier
                int[][] importedGrid = new SaveGrid(null).importGridFromFile();
                if (importedGrid != null) {
                    // Si la grille a été importée avec succès, afficher les options de résolution
                    showSolveOptions(importedGrid);
                }
            }
        });
        mainPanel.add(importButton);

        manualButton = new JButton("Manual Solve");
        manualButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openManualSolver(grid);
            }
        });
        mainPanel.add(manualButton);

        autoButton = new JButton("Auto Solve");
        autoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                solveAutomatically(grid);
            }
        });
        mainPanel.add(autoButton);

        add(mainPanel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void showSolveOptions(int[][] grid) {
        JFrame solveOptionsFrame = new JFrame("Choose Method");
        solveOptionsFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new GridLayout(2, 1));

        manualButton = new JButton("Manual Solve");
        manualButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openManualSolver(grid);
                solveOptionsFrame.dispose(); // Ferme la fenêtre actuelle
            }
        });
        mainPanel.add(manualButton);

        autoButton = new JButton("Auto Solve");
        autoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                solveAutomatically(grid);
                solveOptionsFrame.dispose(); // Ferme la fenêtre actuelle
            }
        });
        mainPanel.add(autoButton);

        solveOptionsFrame.add(mainPanel);
        solveOptionsFrame.pack();
        solveOptionsFrame.setLocationRelativeTo(null);
        solveOptionsFrame.setVisible(true);
    }

    private void openManualSolver(int[][] grid) {
        // Ouvrir une fenêtre pour la résolution manuelle
        SudokuWindow window = new SudokuWindow(grid);
        window.setVisible(true);
        dispose(); // Fermer la fenêtre actuelle
    }

    private void solveAutomatically(int[][] grid) {
        // Utiliser SolveSudoku pour résoudre la grille automatiquement
        SudokuSolver solver = new SudokuSolver(grid);
        if (solver.solve()) {
            int[][] solvedGrid = solver.solve();
            // Ouvrir la grille résolue dans SudokuWindow
            SudokuWindow window = new SudokuWindow(solvedGrid);
            window.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "No solution exists for this Sudoku!");
        }
        dispose(); // Fermer la fenêtre actuelle
    }

    public static void main(String[] args) {
        int[][] grid = new int[9][9]; // Remplacez ceci par votre grille Sudoku
        SwingUtilities.invokeLater(() -> new ChooseMethod(grid));
    }
}*/
