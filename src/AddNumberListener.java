import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 * La classe <code>AddNumberListener</code> définit un écouteur pour l'événement du bouton "Ajouter un nombre".
 * Cet écouteur est utilisé pour permettre à l'utilisateur d'ajouter un nombre à une cellule spécifique de la grille.
 * 
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class AddNumberListener implements ActionListener {
    private JPanel view; // La vue associé à l'écouteur, JPanel car on l'utilise dans InitView et SudokuView.
    private InitModel model; // Le modèle associé à l'écouteur.

    /**
     * Constructeur de la classe <code>AddNumberListener</code>.
     * 
     * @param view La vue associée à l'écouteur.
     * @param model Le modèle associé à l'écouteur.
     */
    public AddNumberListener(JPanel view, InitModel model) {
        this.view = view;
        this.model = model;
    }

    /**
     * Méthode invoquée lors d'un clic sur le bouton "Ajouter un nombre".
     * 
     * @param e L'événement d'action qui a été déclenché.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        // Vérifier si la vue est de type InitView
        if (view instanceof InitView) {
            int row = model.getLastClickedRow();
            int col = model.getLastClickedCol();
            // Vérifier si la position cliquée est valide
            if (SudokuUtils.isValidPosition(row, col)) {
                // Demander à l'utilisateur de saisir un nombre
                String input = JOptionPane.showInputDialog("Entrez un nombre (1 à 9):");
                if (input == null || input.isEmpty()) {
                    return;
                }
                int value;
                try {
                    value = Integer.parseInt(input);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Saisie invalide! Veuillez entrer un nombre valide.", "Avertissement", JOptionPane.WARNING_MESSAGE);
                    return;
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
                // Placer le nombre dans la grille et rafraîchir la vue
                model.getGrid()[row][col] = value;
                view.repaint();
            } else {
                JOptionPane.showMessageDialog(null, "Veuillez cliquer sur la cellule en premier!", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }

        // Vérifier si la vue est de type SudokuView
        if (view instanceof SudokuView) {
            int row = model.getLastClickedRow();
            int col = model.getLastClickedCol();
            // Vérifier si la position cliquée est valide
            if (SudokuUtils.isValidPosition(row, col)) {
                // Demander à l'utilisateur de saisir un nombre
                String input = JOptionPane.showInputDialog("Entrez un nombre (1 à 9):");
                if (input == null || input.isEmpty()) {
                    return;
                }
                int value;
                try {
                    value = Integer.parseInt(input);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Saisie invalide! Veuillez entrer un nombre valide.", "Avertissement", JOptionPane.WARNING_MESSAGE);
                    return;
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
                // Placer le nombre dans la grille et rafraîchir la vue
                model.getGrid()[row][col] = value;
                view.repaint();
            } else {
                JOptionPane.showMessageDialog(null, "Veuillez cliquer sur la cellule en premier!", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
