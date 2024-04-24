import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

/**
 * La classe <code>AutoButtonListener</code> définit un écouteur pour le bouton "Méthode automatique".
 * Cet écouteur est utilisé pour résoudre automatiquement le Sudoku lorsque le bouton "Méthode automatique" est cliqué.
 * 
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class AutoButtonListener implements ActionListener {
    private InitModel initModel; // Le modèle associé à l'écouteur

    /**
     * Constructeur de la classe <code>AutoButtonListener</code>.
     * 
     * @param initModel Le modèle associé à l'écouteur.
     */
    public AutoButtonListener(InitModel initModel) {
        this.initModel = initModel;
    }

    /**
     * Méthode invoquée lors d'un clic sur le bouton "Méthode automatique".
     * 
     * @param e L'événement d'action qui a été déclenché.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        // Résoudre automatiquement le Sudoku et mesurer le temps
        long startTime = System.nanoTime(); // Enregistrer l'heure de début de la résolution
        boolean solved = initModel.solveAutomatically(); // Résoudre le Sudoku automatiquement
        long endTime = System.nanoTime(); // Enregistrer l'heure de fin de la résolution
        long elapsedTime = (endTime - startTime) / 1_000_000; // Calculer le temps écoulé en millisecondes

        // Afficher un message en fonction du résultat de la résolution
        if (solved) {
            JOptionPane.showMessageDialog(null, "Sudoku résolu en " + elapsedTime + " millisecondes.");
            // Ouvrir la fenêtre avec la grille résolue
            SolvedGrid solvedGrid = new SolvedGrid(initModel);
            solvedGrid.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(null, "Pas de solution trouvé, retour au choix de la grille.");
            MainPlayGrid mainPlayGrid = new MainPlayGrid();
        }
    }
}
