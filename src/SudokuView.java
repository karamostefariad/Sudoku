import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SudokuView extends JPanel {
    private InitModel model;
    private SudokuSolver solver; // Instance de SudokuSolver
    public int cellSize = 50;
    public int margin = 20;

    // Déclaration des boutons en tant que champs de classe
    private JButton addNumberButton;
    private JButton addUncertainButton;
    private JButton solveButton;
    private JButton deleteButton;

    public SudokuView(InitModel model, SudokuSolver solver) { // Prend un SudokuSolver en paramètre
        this.model = model;
        this.solver = solver; // Initialise l'instance de SudokuSolver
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

                // Vérifiez si la cellule est initiale avant de permettre l'édition
                if (!model.isInitialCell(clickedRow, clickedCol)) {
                    model.setLastClickedCell(clickedRow, clickedCol);
                    repaint();
                }
            }
        });

        // Initialisation des boutons
        addNumberButton = new JButton("Add Number");
        addUncertainButton = new JButton("Add Uncertain Numbers");
        solveButton = new JButton("Solve");
        deleteButton = new JButton("Delete Number");

        // Ajout des écouteurs d'événements aux boutons
        addNumberButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addNumberButton();
            }
        });
        

        addUncertainButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addUncertainButton();
            }
        });
        

        // Ajout d'un écouteur d'événements au bouton "Solve"
        solveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Vérifier si toutes les cases sont remplies
                if (allCellsFilled()) {
                    // Utiliser l'instance de SudokuSolver pour résoudre le Sudoku
                    if (solver.solve()) {
                        repaint();
                    } else {
                        JOptionPane.showMessageDialog(null, "No solution exists for this Sudoku!");
                    }
                    // Vérifier si le Sudoku est résolu
                    if (allCellsFilled() && solver.isSolved()) {
                        JOptionPane.showMessageDialog(null, "Congratulations! Sudoku solved!");
                        model.stopTimer(); // Arrêter le timer
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Please fill all cells before solving!");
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
        buttonPanel.add(addUncertainButton);
        buttonPanel.add(solveButton);
        buttonPanel.add(deleteButton);
        add(buttonPanel, BorderLayout.EAST);
    }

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

    public void addUncertainButton() {
        int row = model.getLastClickedRow();
        int col = model.getLastClickedCol();
        if (isValidPosition(row, col)) {
            int[] values = new int[4];
            for (int i = 0; i < 4; i++) {
                String input = JOptionPane.showInputDialog("Enter uncertain number " + (i + 1) + " (1-9, 0 to stop):");
                if (input == null || input.isEmpty()) { // Vérifier si la chaîne est nulle ou vide (si l'utilisateur a appuyé sur "Cancel" ou a fermé la boîte de dialogue)
                    break;
                }
                int value;
                try {
                    value = Integer.parseInt(input); // Convertir la chaîne en entier
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Invalid input! Please enter a valid number.");
                    return; // Arrêter le traitement si la conversion échoue
                }
                if (value == 0) {
                    break;
                }
                if (!isValidNumber(value)) {
                    JOptionPane.showMessageDialog(null, "Invalid input! Please enter valid numbers (1-9).");
                    return;
                }
                if (!model.canPlaceNumber(row, col, value)) {
                    JOptionPane.showMessageDialog(null, "This number cannot be placed here due to conflicting placements.");
                    return;
                }
                values[i] = value;
            }
            for (int i = 0; i < 4; i++) {
                if (values[i] != 0) { // Ajouter cette vérification pour éviter de répéter l'affichage de la boîte de dialogue si le nombre est zéro
                    model.getGrid()[row][col] |= (values[i] << (i * 4));
                }
            }
            repaint();
        } else {
            JOptionPane.showMessageDialog(null, "Please click on a cell first!");
        }
    }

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

    // Méthode pour vérifier la validité de la position de la cellule
    public boolean isValidPosition(int row, int col) {
        return row >= 0 && row < 9 && col >= 0 && col < 9;
    }

    // Méthode pour vérifier la validité du nombre entré
    public boolean isValidNumber(int value) {
        return value >= 1 && value <= 9;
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

    // Méthode pour vérifier si toutes les cases sont remplies
    private boolean allCellsFilled() {
        int[][] grid = model.getGrid();
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (grid[i][j] == 0) {
                    return false;
                }
            }
        }
        return true;
    }
}