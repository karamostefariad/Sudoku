/**
 * La classe <code>InitView</code> est utilisée pour la vue de InitWindow.
 *  
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class InitView extends JPanel {
    private InitModel model;
    public int cellSize = 50;
    public int margin = 20;

    // Déclaration des boutons en tant que champs de classe
    private JButton addNumberButton;
    private JButton deleteButton;
    private JButton saveButton;

    public InitView(InitModel model, SudokuSolver solver) { // Prend un SudokuSolver en paramètre
        this.model = model;
        setPreferredSize(new Dimension(1000, 800));
        setBackground(Color.WHITE);

        // Ajout d'un écouteur de clic de souris pour détecter la position cliquée
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int mouseX = e.getX();
                int mouseY = e.getY();
                int clickedRow = (mouseY - margin) / cellSize;
                int clickedCol = (mouseX - margin) / cellSize;

                if (isValidPosition(clickedRow, clickedCol)) {
                    model.setLastClickedCell(clickedRow, clickedCol);
                    repaint();
                }
            }
        });

        // Initialisation des boutons
        addNumberButton = new JButton("Add Number");
        deleteButton = new JButton("Delete Number");
        saveButton = new JButton("Save");

        // Ajout des écouteurs d'événements aux boutons
        addNumberButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addNumberButton();
            }
        });
        
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Vérifier si le Sudoku a été résolu avec succès
                if (model.solveAutomatically()) {
                    // Le Sudoku a été résolu avec succès, permettre l'enregistrement
                    SaveGrid saveGrid = new SaveGrid(model);
                    saveGrid.saveGridToFile(); // Appeler la méthode saveGridToFile
                } else {
                    // Le Sudoku n'a pas été résolu avec succès, afficher un message d'erreur
                    JOptionPane.showMessageDialog(null, "Cannot save the grid until the Sudoku is successfully solved!");
                }
            }
        });
    

         // Ajout d'un écouteur d'événements au bouton pour supprimer un nombre
         deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteNumber();
            }
        });

        // Ajout des boutons au panneau latéral
        setLayout(new BorderLayout());
        JPanel buttonPanel = new JPanel(new GridLayout(4, 1));
        buttonPanel.add(addNumberButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(saveButton);
        add(buttonPanel, BorderLayout.EAST);
    }

    /**
     * Paramètrage du bouton addNumberButton
     */
    public void addNumberButton() {
        int row = model.getLastClickedRow();
        int col = model.getLastClickedCol();
        if (isValidPosition(row, col)) {
            String input = JOptionPane.showInputDialog("Enter a number (1-9):");
            if (input == null || input.isEmpty()) {
                return;
            }
            int value;
            try {
                value = Integer.parseInt(input);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Invalid input! Please enter a valid number.");
                return;
            }
            if (!isValidNumber(value)) {
                JOptionPane.showMessageDialog(null, "Invalid input! Please enter a number between 1 and 9.");
                return;
            }
            if (!model.canPlaceNumber(row, col, value)) {
                JOptionPane.showMessageDialog(null, "This number cannot be placed here due to conflicting placements.");
                return;
            }
            model.getGrid()[row][col] = value;
            repaint();
        } else {
            JOptionPane.showMessageDialog(null, "Please click on a cell first!");
        }
    }

    /**
     * Paramètrage du bouton deleteNumber
     */
    public void deleteNumber() {
        int row = model.getLastClickedRow();
        int col = model.getLastClickedCol();
        if (isValidPosition(row, col)) {
            model.getGrid()[row][col] = 0;
            repaint();
        } else {
            JOptionPane.showMessageDialog(null, "Please click on a cell first!");
        }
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

    /**
     * Méthode pour vérifier la validité de la position de la cellule
     * @param row
     * @param col
     * @return
     */
    public boolean isValidPosition(int row, int col) {
        return row >= 0 && row < 9 && col >= 0 && col < 9;
    }

    /**
     * Méthode pour vérifier la validité du nombre entré
     * @param value
     * @return
     */
    public boolean isValidNumber(int value) {
        return value >= 1 && value <= 9;
    }
}