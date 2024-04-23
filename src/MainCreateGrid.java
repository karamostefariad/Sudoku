import javax.swing.*;
import java.awt.*;

/**
 * La classe <code>MainCreateGrid</code> est utilisée afficher une fenêtre de choix :
 * - Importer un fichier contenant une grille.
 * - Créer une grille à partir de 0.
 * 
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class MainCreateGrid extends JFrame {
    public MainCreateGrid() {
        setTitle("Sudoku Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new FlowLayout());

        JButton importButton = new JButton("Import File");
        importButton.addActionListener(new ImportButtonListener());
        mainPanel.add(importButton);

        JButton createButton = new JButton("Create Grid");
        createButton.addActionListener(new CreateButtonListener());
        mainPanel.add(createButton);

        add(mainPanel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainCreateGrid::new);
    }
}
