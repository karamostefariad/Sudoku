import javax.swing.*;
import java.awt.*;

/**
 * La classe <code>InitView</code> est utilisée pour la vue de InitWindow.
 * Elle représente l'interface graphique permettant à l'utilisateur d'interagir avec l'application de Sudoku
 * lors de la phase d'initialisation.
 *  
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class InitView extends JPanel {
    private InitModel model; // Le modèle associé à la vue
    public int cellSize = 50; // Taille d'une cellule
    public int margin = 20; // Marge de la grille

    // Déclaration des boutons en tant que champs de classe
    public JButton addNumberButton; // Bouton pour ajouter un nombre
    private JButton deleteButton; // Bouton pour supprimer un nombre
    private JButton saveButton; // Bouton pour sauvegarder

    /**
     * Constructeur de la classe <code>InitView</code>.
     * 
     * @param model Le modèle de l'application.
     * @param solver Le solveur de Sudoku.
     */
    public InitView(InitModel model, SudokuSolver solver) {
        this.model = model;
        setPreferredSize(new Dimension(1000, 800)); // Définition de la taille préférée de la vue
        setBackground(Color.WHITE); // Définition de la couleur de fond

        // Ajout d'un écouteur de clic de souris pour détecter la position cliquée
        addMouseListener(new InitMouseClickListener(model, this));

        // Initialisation des boutons
        addNumberButton = new JButton("Ajouter un nombre"); // Bouton pour ajouter un nombre
        deleteButton = new JButton("Supprimer un nombre"); // Bouton pour supprimer un nombre
        saveButton = new JButton("Sauvegarder"); // Bouton pour sauvegarder

        // Ajout des écouteurs d'événements aux boutons
        addNumberButton.addActionListener(new AddNumberListener(this, model)); // Écouteur pour ajouter un nombre
        saveButton.addActionListener(new SaveButtonListener(model, this)); // Écouteur pour sauvegarder
        deleteButton.addActionListener(new DeleteNumberListener(model, this)); // Écouteur pour supprimer un nombre

        // Ajout des boutons au panneau latéral
        setLayout(new BorderLayout());
        JPanel buttonPanel = new JPanel(new GridLayout(4, 1)); // Panneau pour les boutons disposés verticalement
        buttonPanel.add(addNumberButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(saveButton);
        add(buttonPanel, BorderLayout.EAST); // Ajout du panneau des boutons à droite de la vue
    }

    /**
     * Méthode pour dessiner la grille Sudoku.
     * 
     * @param g L'objet Graphics utilisé pour dessiner.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); // Appel de la méthode paintComponent de la classe parente
        int[][] grid = model.getGrid(); // Récupération de la grille du modèle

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
                int value = grid[i][j]; // Valeur de la cellule
                g.setColor(Color.BLACK); // Couleur des traits

                // Dessin du cadre de la cellule
                g.drawRect(margin + j * cellSize, margin + i * cellSize, cellSize, cellSize);

                // Affichage de la valeur de la cellule si elle est non nulle
                if (value != 0) {
                    if (value < 10) {
                        // Affichage de la valeur au centre de la cellule
                        g.drawString(String.valueOf(value), margin + j * cellSize + cellSize / 2, margin + i * cellSize + cellSize / 2);
                    }
                }
            }
        }

        // Dessin des lignes de la grille
        g.setColor(Color.BLUE); // Couleur des lignes
        for (int i = 0; i <= 9; i++) {
            if (i % 3 == 0) {
                // Dessin des lignes plus épaisses aux intersections des régions
                g.drawLine(margin, margin + i * cellSize, margin + 9 * cellSize, margin + i * cellSize);
                g.drawLine(margin + i * cellSize, margin, margin + i * cellSize, margin + 9 * cellSize);
            }
        }
    }
}
