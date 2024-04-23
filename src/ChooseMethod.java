import javax.swing.*;
import java.awt.*;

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
        manualButton.addActionListener(new ManualButtonListener(initModel));
        mainPanel.add(manualButton);

        autoButton = new JButton("Auto Solve");
        autoButton.addActionListener(new AutoButtonListener(initModel));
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
