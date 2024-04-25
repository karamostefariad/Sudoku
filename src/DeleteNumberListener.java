import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 * La classe <code>DeleteNumberListener</code> définit un écouteur pour le bouton de suppression de nombre.
 * Lorsque le bouton est cliqué, cet écouteur supprime le nombre de la cellule spécifiée dans la vue associée.
 * 
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class DeleteNumberListener implements ActionListener {
    private InitModel model; // Le modèle associé à l'écouteur
    private JPanel view; // La vue associée à l'écouteur

    /**
     * Constructeur de la classe <code>DeleteNumberListener</code>.
     * 
     * @param model Le modèle associé à l'écouteur.
     * @param view La vue associée à l'écouteur.
     */
    public DeleteNumberListener(InitModel model, JPanel view) {
        this.model = model;
        this.view = view;
    }

    /**
     * Méthode invoquée lorsque le bouton est cliqué.
     * 
     * @param e L'événement d'action qui a été déclenché.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        // Vérifier le type de la vue pour traiter l'événement en conséquence
        if (view instanceof SudokuView) {
            int row = model.getLastClickedRow();
            int col = model.getLastClickedCol();
            // Vérifier si la position cliquée est valide
            if (SudokuUtils.isValidPosition(row, col)) {
                // Réinitialiser la valeur de la cellule à 0 pour la supprimer
                model.getGrid()[row][col] = 0;
                // Actualiser la vue
                view.repaint();
            } else {
                JOptionPane.showMessageDialog(null, "Veuillez cliquer sur la cellule en premier!", "Avertissement", JOptionPane.WARNING_MESSAGE);
            }
        }
        if (view instanceof InitView) {
            int row = model.getLastClickedRow();
            int col = model.getLastClickedCol();
            // Vérifier si la position cliquée est valide
            if (SudokuUtils.isValidPosition(row, col)) {
                // Réinitialiser la valeur de la cellule à 0 pour la supprimer
                model.getGrid()[row][col] = 0;
                // Actualiser la vue
                view.repaint();
            } else {
                JOptionPane.showMessageDialog(null, "Veuillez cliquer sur la cellule en premier!", "Avertissement", JOptionPane.WARNING_MESSAGE);
            }
        }
    }
}
