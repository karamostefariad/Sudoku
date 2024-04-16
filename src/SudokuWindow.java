import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SudokuWindow extends JFrame {
    private SudokuView sudokuView;
    private SudokuModel sudokuModel;
    private SudokuSolver sudokuSolver;

    public SudokuWindow(int[][] grid) {
        setTitle("Sudoku Grid");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Initialisation du modèle, de la vue et du solveur
        sudokuModel = new SudokuModel();
        sudokuModel.setGrid(grid); // Utilisez setGrid pour initialiser le modèle avec la grille donnée
        sudokuSolver = new SudokuSolver(sudokuModel.getGrid());
        sudokuView = new SudokuView(sudokuModel, sudokuSolver);

        // Bouton pour ajouter un nombre
        JButton addNumberButton = new JButton("Add Number");
        addNumberButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Appeler la méthode pour ajouter un nombre dans la vue
                sudokuView.addNumberButton();
            }
        });

        // Bouton pour supprimer un nombre
        JButton deleteButton = new JButton("Delete Number");
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Appeler la méthode pour supprimer un nombre dans la vue
                sudokuView.deleteNumber();
            }
        });

        // Bouton pour sauvegarder la grille
        JButton solveButton = new JButton("Solve Grid");
        solveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Code pour sauvegarder la grille dans un fichier
                //sudokuView.saveGrid();
            }
        });

        // Ajout des boutons à droite de la grille
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.add(addNumberButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(solveButton);

        // Ajout de la vue et des boutons à la fenêtre
        getContentPane().add(sudokuView, BorderLayout.CENTER);
        getContentPane().add(buttonPanel, BorderLayout.EAST);

        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            int[][] grid = new int[9][9]; // Remplacez ceci par votre grille Sudoku
            JFrame frame = new SudokuWindow(grid);
            frame.setVisible(true);
        });
    }
}