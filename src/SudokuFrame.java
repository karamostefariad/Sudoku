import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

public class SudokuFrame extends JFrame {
    public SudokuFrame() {
        setTitle("Sudoku Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new FlowLayout());

        JButton importButton = new JButton("Import File");
        importButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                File file = FileImporter.importFile(SudokuFrame.this);
                if (file != null) {
                    // Faire quelque chose avec le fichier importé
                    System.out.println("File selected: " + file.getAbsolutePath());
                }
            }
        });
        mainPanel.add(importButton);

        JButton createButton = new JButton("Create Grid");
        createButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Créer une nouvelle fenêtre avec une grille vide du modèle Sudoku MVC
                setVisible(false);
                SudokuModel model = new SudokuModel();
                SudokuSolver solver = new SudokuSolver(model.getGrid());
                SudokuView view = new SudokuView(model, solver);
                SudokuController controller = new SudokuController(model, view, solver);
                SudokuWindow sudokuWindow = new SudokuWindow(); // Crée une nouvelle instance de SudokuWindow
                sudokuWindow.setVisible(true); // Affiche la fenêtre SudokuWindow
            }
        });
        mainPanel.add(createButton);

        add(mainPanel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SudokuFrame::new);
    }
}