import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * La classe <code>SudokuView</code> représente la vue graphique de la grille Sudoku.
 * Cette vue permet à l'utilisateur d'interagir avec la grille en ajoutant ou en supprimant des nombres.
 * 
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class SudokuView extends JPanel {
    private InitModel model; // Le modèle de la grille Sudoku
    private SudokuSolver solver; // L'instance de SudokuSolver pour résoudre la grille
    public int cellSize = 50; // Taille de chaque cellule de la grille
    public int margin = 20; // Marge autour de la grille

    // Déclaration des boutons en tant que champs de classe
    private JButton addNumberButton;
    private JButton addUncertainButton;
    private JButton solveButton;
    private JButton deleteButton;

    /**
     * Constructeur de la classe <code>SudokuView</code>.
     * Initialise la vue graphique de la grille Sudoku.
     * 
     * @param model Le modèle de la grille Sudoku.
     * @param solver L'instance de SudokuSolver pour résoudre la grille.
     */
    public SudokuView(InitModel model, SudokuSolver solver) {
        this.model = model;
        this.solver = solver;
        setPreferredSize(new Dimension(1000, 800)); // Taille préférée de la vue
        setBackground(Color.WHITE); // Couleur de fond de la vue

        // Ajout d'un écouteur de clic de souris pour détecter la position cliquée
        addMouseListener(new SudokuMouseClickListener(model, this));

        // Initialisation des boutons
        addNumberButton = new JButton("Ajouter un nombre");
        addUncertainButton = new JButton("Ajouter des nombres incertains");
        deleteButton = new JButton("Supprimer un nombre");
        solveButton = new JButton("Fini");

        // Ajout des écouteurs d'événements aux boutons
        addNumberButton.addActionListener(new AddNumberListener(this, model));
        addUncertainButton.addActionListener(new AddUncertainListener(model, this));
        deleteButton.addActionListener(new DeleteNumberListener(model, this));
        solveButton.addActionListener(new SolveListener(model, this, solver));

        // Ajout des boutons au panneau latéral
        setLayout(new BorderLayout());
        JPanel buttonPanel = new JPanel(new GridLayout(4, 1));
        buttonPanel.add(addNumberButton);
        buttonPanel.add(addUncertainButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(solveButton);
        add(buttonPanel, BorderLayout.EAST);
    }

    // Méthode pour dessiner la grille Sudoku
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
                    } else {
                        int[] uncertainNumbers = getUncertainNumbers(value);
                        for (int k = 0; k < 4; k++) {
                            int digit = uncertainNumbers[k];
                            if (digit != 0) {
                                g.drawString(String.valueOf(digit), margin + j * cellSize + cellSize / 4 + (k % 2) * cellSize / 2, margin + i * cellSize + cellSize / 4 + (k / 2) * cellSize / 2);
                            }
                        }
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

    // Méthode pour obtenir les nombres incertains à partir du nombre entier
    private int[] getUncertainNumbers(int value) {
        int[] uncertainNumbers = new int[4];
        for (int i = 0; i < 4; i++) {
            uncertainNumbers[i] = (value >> (i * 4)) & 0xF;
        }
        return uncertainNumbers;
    }

    // Méthode pour ajouter un écouteur d'événements pour le bouton "Solve"
    public void addSolveListener(ActionListener listener) {
        solveButton.addActionListener(listener);
    }
}
