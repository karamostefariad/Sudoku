import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * La classe <code>InitMouseClickListener</code> représente le modèle pour écouter les clics de souris dans la vue InitView.
 * 
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class InitMouseClickListener extends MouseAdapter {
    private InitModel model; // Le modèle associé à l'écouteur
    private InitView view; // La vue associée à l'écouteur

    /**
     * Constructeur de la classe <code>InitMouseClickListener</code>.
     * 
     * @param model Le modèle de l'application.
     * @param view La vue de l'application.
     */
    public InitMouseClickListener(InitModel model, InitView view) {
        this.model = model;
        this.view = view;
    }

    /**
     * Méthode appelée lorsque la souris est cliquée.
     * 
     * @param e L'événement de la souris.
     */
    @Override
    public void mouseClicked(MouseEvent e) {
        int mouseX = e.getX(); // Position X du clic de souris
        int mouseY = e.getY(); // Position Y du clic de souris
        int clickedRow = (mouseY - view.margin) / view.cellSize; // Ligne sur laquelle le clic de souris est effectué
        int clickedCol = (mouseX - view.margin) / view.cellSize; // Colonne sur laquelle le clic de souris est effectué

        if (SudokuUtils.isValidPosition(clickedRow, clickedCol)) {
            model.setLastClickedCell(clickedRow, clickedCol); // Définir la dernière cellule cliquée dans le modèle
            view.repaint(); // Rafraîchir la vue
        }
    }
}
