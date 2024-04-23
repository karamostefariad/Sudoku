import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

/**
 * Classe pour écouter le bouton "Auto Solve".
 */
public class AutoButtonListener implements ActionListener {
    private InitModel initModel;

    public AutoButtonListener(InitModel initModel) {
        this.initModel = initModel;
    }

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
            SolvedGrid solvedGrid = new SolvedGrid(initModel);
            solvedGrid.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(null, "Pas de solution trouvé, retour au menu principal");
        }
    }
}
