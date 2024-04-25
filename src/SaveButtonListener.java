import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

/**
 * La classe <code>SaveButtonListener</code> est un écouteur d'événements pour le bouton d'enregistrement.
 * Elle permet de réagir aux clics sur ce bouton en vérifiant si le Sudoku peut être résolu et enregistrant la grille si résolu.
 * 
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class SaveButtonListener implements ActionListener {
    private InitModel model; // Le modèle d'initialisation associé à l'écouteur
    private InitView view; // La vue associée à l'écouteur

    /**
     * Constructeur de la classe <code>SaveButtonListener</code>.
     * 
     * @param model Le modèle d'initialisation associé à l'écouteur.
     * @param view La vue associée à l'écouteur.
     */
    public SaveButtonListener(InitModel model, InitView view) {
        this.model = model;
        this.view = view;
    }

    /**
     * Méthode invoquée lorsqu'un événement d'action est déclenché par le bouton d'enregistrement.
     * Cette méthode vérifie si le Sudoku peut être résolu et enregistre la grille si résolu.
     * 
     * @param e L'événement d'action qui a été déclenché.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        // Vérifier si le Sudoku peut être résolu
        if (model.isSolvable()) {
            // Le Sudoku peut être résolu, permettre l'enregistrement
            SaveGrid saveGrid = new SaveGrid(model);
            saveGrid.saveGridToFile(); // Appeler la méthode saveGridToFile
        } else {
            // Le Sudoku ne peut pas être résolu, afficher un message d'avertissement
            JOptionPane.showMessageDialog(null, "Pas de résolution possible avec cette disposition de la grille.", "Avetissement", JOptionPane.WARNING_MESSAGE);
        }
    }
}
