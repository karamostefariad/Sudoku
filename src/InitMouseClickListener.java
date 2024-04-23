import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Classe pour écouter les clics de souris dans la vue InitView.
 */
public class InitMouseClickListener extends MouseAdapter {
    private InitModel model;
    private InitView view;

    public InitMouseClickListener(InitModel model, InitView view) {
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
            model.setLastClickedCell(clickedRow, clickedCol);
            view.repaint();
        }
    }
}
