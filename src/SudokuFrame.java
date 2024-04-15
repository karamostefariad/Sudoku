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
                // Utiliser la classe SaveGrid pour importer la grille à partir du fichier
                new SaveGrid(null).importGridFromFile();
            }
        });
        mainPanel.add(importButton);

        JButton createButton = new JButton("Create Grid");
        createButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Créer une nouvelle fenêtre avec une grille vide du modèle Sudoku MVC
                setVisible(false);
                InitModel model = new InitModel();
                SudokuSolver solver = new SudokuSolver(model.getGrid());
                InitView view = new InitView(model, solver);
                InitController controller = new InitController(model, view, solver);
                InitWindow initWindow = new InitWindow(model);
                initWindow.setVisible(true);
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
