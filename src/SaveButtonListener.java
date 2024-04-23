import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

/**
 * Classe pour écouter le bouton d'ajout de nombres incertains.
 */
public class SaveButtonListener implements ActionListener {
    private InitModel model;
    private InitView view;

    public SaveButtonListener(InitModel model, InitView view) {
        this.model = model;
        this.view = view;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Vérifier si le Sudoku a été résolu avec succès
        if (model.solveAutomatically()) {
            // Le Sudoku a été résolu avec succès, permettre l'enregistrement
            SaveGrid saveGrid = new SaveGrid(model);
            saveGrid.saveGridToFile(); // Appeler la méthode saveGridToFile
        } else {
            // Le Sudoku n'a pas été résolu avec succès, afficher un message d'erreur
            JOptionPane.showMessageDialog(null, "Cannot save the grid until the Sudoku is successfully solved!");
        }
    }
}