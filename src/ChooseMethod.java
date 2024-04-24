import javax.swing.*;
import java.awt.*;

/**
 * La classe <code>ChooseMethod</code> est utilisée pour créer la fenêtre de choix de la méthode de résolution du sudoku.
 * Elle permet à l'utilisateur de choisir entre une méthode de résolution manuelle ou automatique.
 *  
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class ChooseMethod extends JFrame {
    /**
     * Composant du bouton "Méthode manuelle".
     */
    private JButton manualButton;

    /**
     * Composant du bouton "Méthode automatique".
     */
    private JButton autoButton;

    /**
     * Référence au modèle du MVC.
     */
    private InitModel initModel;

    /**
     * Constructeur de la classe <code>ChooseMethod</code>.
     * 
     * @param initModel Le modèle du MVC.
     */
    public ChooseMethod(InitModel initModel) {
        this.initModel = initModel;

        setTitle("Choissisez une méthode");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Création des boutons pour choisir la méthode de résolution
        JPanel mainPanel = new JPanel(new GridLayout(2, 1));

        manualButton = new JButton("Méthode manuelle");
        manualButton.addActionListener(new ManualButtonListener(initModel));
        mainPanel.add(manualButton);

        autoButton = new JButton("Méthode automatique");
        autoButton.addActionListener(new AutoButtonListener(initModel));
        mainPanel.add(autoButton);

        add(mainPanel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * Méthode principale pour lancer l'application.
     * 
     * @param args Les arguments de la ligne de commande.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ChooseMethod(new InitModel()));
    }
}
