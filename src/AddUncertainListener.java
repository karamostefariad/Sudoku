import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

/**
 * La classe <code>AddUncertainListener</code> définit un écouteur pour l'événement du bouton "Ajouter un nombre incertain".
 * Cet écouteur est utilisé pour permettre à l'utilisateur d'ajouter un nombre incertain à une cellule spécifique de la grille.
 * 
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class AddUncertainListener implements ActionListener {
    private InitModel model; // Le model associé à l'écouteur
    private SudokuView view; // La vue associé à l'écouteur

    /**
     * Constructeur de la classe <code>AddUncertainListener</code>.
     * 
     * @param model Le model associé à l'écouteur.
     * @param view La vue associé à l'écouteur.
     */
    public AddUncertainListener(InitModel model, SudokuView view) {
        this.model = model;
        this.view = view;
    }

    /**
     * Méthode invoquée lors d'un clic sur le bouton "Ajouter un nombre incertain".
     * 
     * @param e L'événement d'action qui a été déclenché.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        int row = model.getLastClickedRow();
        int col = model.getLastClickedCol();
        if (SudokuUtils.isValidPosition(row, col)) {
            int[] values = new int[4];
            for (int i = 0; i < 4; i++) {
                String input = JOptionPane.showInputDialog("Entrez un nombre incertain " + (i + 1) + " (1 à 9, 0 si fini):");
                int value = Integer.parseInt(input);
                if (value == 0) {
                    break;
                }
                // Vérifier si le nombre saisi est valide
                if (!SudokuUtils.isValidNumber(value)) {
                    JOptionPane.showMessageDialog(null, "Saisie invalide! Veuillez entrer un nombre entre 1 et 9.", "Avertissement", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                // Vérifier si le nombre peut être placé à cette position
                if (!model.canPlaceNumber(row, col, value)) {
                    JOptionPane.showMessageDialog(null, "Ce nombre ne peut pas être placé à cause d'un conflit de placement.", "Avertissement", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                values[i] = value;
            }

            // Ajout des nombres incertains à la case spécifiée
            for (int i = 0; i < 4; i++) {
                model.getGrid()[row][col] |= (values[i] << (i * 4));
            }
            view.repaint(); // Rafraîchit la vue
        } else {
            JOptionPane.showMessageDialog(null, "Veuillez cliquer sur la cellule en premier!", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
}
