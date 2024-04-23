/**
 * La classe <code>InitView</code> est utilisée pour la vue de InitWindow.
 *  
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
import javax.swing.*;
import java.awt.*;

public class InitView extends JPanel {
    private InitModel model;
    public int cellSize = 50;
    public int margin = 20;

    // Déclaration des boutons en tant que champs de classe
    public JButton addNumberButton;
    private JButton deleteButton;
    private JButton saveButton;

    public InitView(InitModel model, SudokuSolver solver) { // Prend un SudokuSolver en paramètre
        this.model = model;
        setPreferredSize(new Dimension(1000, 800));
        setBackground(Color.WHITE);

        // Ajout d'un écouteur de clic de souris pour détecter la position cliquée
        addMouseListener(new InitMouseClickListener(model, this));

        // Initialisation des boutons
        addNumberButton = new JButton("Add Number");
        deleteButton = new JButton("Delete Number");
        saveButton = new JButton("Save");

        // Ajout des écouteurs d'événements aux boutons
        addNumberButton.addActionListener(new AddNumberListener(this, model));
        saveButton.addActionListener(new SaveButtonListener(model, this));
        deleteButton.addActionListener(new DeleteNumberListener(model, this));

        // Ajout des boutons au panneau latéral
        setLayout(new BorderLayout());
        JPanel buttonPanel = new JPanel(new GridLayout(4, 1));
        buttonPanel.add(addNumberButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(saveButton);
        add(buttonPanel, BorderLayout.EAST);
    }

    /**
     * Méthode pour dessiner la grille Sudoku
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int[][] grid = model.getGrid();

        // Coloration de la cellule cliquée en gris
        int lastClickedRow = model.getLastClickedRow();
        int lastClickedCol = model.getLastClickedCol();
        if (lastClickedRow != -1 && lastClickedCol != -1) {
            g.setColor(Color.GRAY);
            g.fillRect(margin + lastClickedCol * cellSize + 1, margin + lastClickedRow * cellSize + 1, cellSize - 1, cellSize - 1);
        }

        // Dessin des cellules de la grille
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                int value = grid[i][j];
                g.setColor(Color.BLACK);
                g.drawRect(margin + j * cellSize, margin + i * cellSize, cellSize, cellSize);
                if (value != 0) {
                    if (value < 10) {
                        g.drawString(String.valueOf(value), margin + j * cellSize + cellSize / 2, margin + i * cellSize + cellSize / 2);
                    }
                }
            }
        }

        // Dessin des lignes de la grille
        g.setColor(Color.BLUE);
        for (int i = 0; i <= 9; i++) {
            if (i % 3 == 0) {
                g.drawLine(margin, margin + i * cellSize, margin + 9 * cellSize, margin + i * cellSize);
                g.drawLine(margin + i * cellSize, margin, margin + i * cellSize, margin + 9 * cellSize);
            }
        }
    }
}
