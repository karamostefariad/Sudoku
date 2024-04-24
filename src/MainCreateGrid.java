import javax.swing.*;
import java.awt.*;

/**
 * La classe <code>MainCreateGrid</code> est utilisée pour afficher une fenêtre de choix :
 * - Importer un fichier contenant une grille.
 * - Créer une grille à partir de zéro.
 *  
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class MainCreateGrid extends JFrame {
    /**
     * Constructeur de la classe <code>MainCreateGrid</code>.
     * Initialise et affiche la fenêtre permettant de choisir entre importer un fichier ou créer une grille.
     */
    public MainCreateGrid() {
        setTitle("Menu Sudoku"); // Définition du titre de la fenêtre
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Fermeture de l'application lors de la fermeture de la fenêtre

        JPanel mainPanel = new JPanel(new FlowLayout()); // Création d'un panneau principal avec un layout de type FlowLayout

        JButton importButton = new JButton("Importer le fichier"); // Bouton pour importer un fichier
        importButton.addActionListener(new ImportButtonListener()); // Ajout d'un écouteur d'événements pour le bouton d'importation
        mainPanel.add(importButton); // Ajout du bouton d'importation au panneau principal

        JButton createButton = new JButton("Créer une grille vide"); // Bouton pour créer une grille
        createButton.addActionListener(new CreateButtonListener()); // Ajout d'un écouteur d'événements pour le bouton de création
        mainPanel.add(createButton); // Ajout du bouton de création au panneau principal

        add(mainPanel); // Ajout du panneau principal à la fenêtre
        pack(); // Ajustement de la taille de la fenêtre pour s'adapter au contenu
        setLocationRelativeTo(null); // Centrage de la fenêtre sur l'écran
        setVisible(true); // Rendre la fenêtre visible
    }

    /**
     * Méthode principale pour lancer l'application.
     * 
     * @param args Les arguments de la ligne de commande (non utilisés ici).
     */
    public static void main(String[] args) {
        // Utilisation de SwingUtilities pour assurer que la création de l'interface graphique est effectuée dans l'EDT
        SwingUtilities.invokeLater(MainCreateGrid::new);
    }
}
