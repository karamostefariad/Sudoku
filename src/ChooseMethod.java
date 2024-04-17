/**
 * La classe <code>ChooseMethod</code> est utilisée pour créer la fenêtre de choix de la méthode de résolution du sudoku.
 * Elle peut être :
 * - Manuelle
 * - Automatique
 *  
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ChooseMethod extends JFrame {
    /**
     * Composante du bouton Manuelle.
     */
    private JButton manualButton;

    /**
     * Composante du bouton Automatique.
     */
    private JButton autoButton;

    /**
     * Fait appel au modèle du MVC.
     */
    private InitModel initModel;

    /**
     * Classe qui défini les boutons.
     * @param initModel
     */
    public ChooseMethod(InitModel initModel) {
        this.initModel = initModel;

        setTitle("Choissisez une méthode");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        /**
         * Création de deux boutons afin de choisir la méthode d'execution du sudoku.
         * - Méthode Manuelle : C'est l'utilisateur qui résoud le sudoku.
         * - Méthode Automatique : C'est le programme qui résoud le sudoku.
         */
        JPanel mainPanel = new JPanel(new GridLayout(2, 1));

        manualButton = new JButton("Méthode Manuelle");
        manualButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Créer une nouvelle fenêtre avec une grille vide du modèle Sudoku MVC
                setVisible(false);
                SudokuSolver solver = new SudokuSolver(initModel.getGrid());
                SudokuView view = new SudokuView(initModel, solver);
                SudokuController controller = new SudokuController(initModel, view, solver);
                SudokuWindow sudokuWindow = new SudokuWindow(initModel);
                sudokuWindow.setVisible(true);
            }
        });
        mainPanel.add(manualButton);

        autoButton = new JButton("Auto Solve");
        autoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Résoudre automatiquement le Sudoku et mesurer le temps
                long startTime = System.nanoTime();
                boolean solved = initModel.solveAutomatically();
                long endTime = System.nanoTime();
                long elapsedTime = (endTime - startTime) / 1_000_000; // Convertir en millisecondes

                if (solved) {
                    JOptionPane.showMessageDialog(null, "Sudoku résolu en " + elapsedTime + " millisecondes");
                    // Ouvrir la fenêtre avec la grille résolue
                    setVisible(false);
                    SolvedGrid solvedGrid = new SolvedGrid(initModel);
                    solvedGrid.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "Pas de solution trouvé, retour au menu principal");
                    dispose();
                    MainMenu mainMenu = new MainMenu();
                    mainMenu.setVisible(true);
                }
            }
        });
        mainPanel.add(autoButton);

        add(mainPanel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ChooseMethod(new InitModel()));
    }
}
