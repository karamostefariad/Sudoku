import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * La classe <code>SudokuMouseClickListener</code> est utilisée pour écouter les clics de souris dans la vue SudokuView.
 * Elle permet de détecter les clics de souris sur les cellules de la grille Sudoku et de mettre à jour le modèle
 * pour indiquer quelle cellule a été cliquée.
 * 
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class SudokuMouseClickListener extends MouseAdapter {
    private InitModel model; // Le modèle d'initialisation du Sudoku associé à l'écouteur de clic de souris
    private SudokuView view; // La vue SudokuView associée à l'écouteur de clic de souris

    /**
     * Constructeur de la classe <code>SudokuMouseClickListener</code>.
     * 
     * @param model Le modèle d'initialisation du Sudoku.
     * @param view La vue SudokuView où les clics de souris seront détectés.
     */
    public SudokuMouseClickListener(InitModel model, SudokuView view) {
        this.model = model;
        this.view = view;
    }

    /**
     * Méthode invoquée lorsque la souris est cliquée dans la vue SudokuView.
     * Cette méthode détecte les clics de souris sur les cellules de la grille Sudoku
     * et met à jour le modèle pour indiquer quelle cellule a été cliquée.
     * 
     * @param e L'événement de souris qui a été déclenché.
     */
    @Override
    public void mouseClicked(MouseEvent e) {
        int mouseX = e.getX(); // Position horizontale du clic de souris
        int mouseY = e.getY(); // Position verticale du clic de souris
        int clickedRow = (mouseY - view.margin) / view.cellSize; // Ligne de la cellule cliquée
        int clickedCol = (mouseX - view.margin) / view.cellSize; // Colonne de la cellule cliquée
    
        if (SudokuUtils.isValidPosition(clickedRow, clickedCol)) {
            // Vérifie si la cellule est initiale avant de permettre l'édition
            if (!model.isInitialCell(clickedRow, clickedCol)) {
                // Met à jour le modèle pour indiquer quelle cellule a été cliquée
                model.setLastClickedCell(clickedRow, clickedCol);
                // Rafraîchit la vue pour refléter les changements
                view.repaint();
            }
        }
    }    
}
