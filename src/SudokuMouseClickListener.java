import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Classe pour écouter les clics de souris dans la vue SudokuView.
 */
public class SudokuMouseClickListener extends MouseAdapter {
    private InitModel model;
    private SudokuView view;

    public SudokuMouseClickListener(InitModel model, SudokuView view) {
        this.model = model;
        this.view = view;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        int mouseX = e.getX();
        int mouseY = e.getY();
        int clickedRow = (mouseY - view.margin) / view.cellSize;
        int clickedCol = (mouseX - view.margin) / view.cellSize;
    
        if (SudokuUtils.isValidPosition(clickedRow, clickedCol)) {
            // Vérifiez si la cellule est initiale avant de permettre l'édition
            if (!model.isInitialCell(clickedRow, clickedCol)) {
                model.setLastClickedCell(clickedRow, clickedCol);
                view.repaint();
            }
        }
    }    
}
