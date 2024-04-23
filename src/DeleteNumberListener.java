import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class DeleteNumberListener implements ActionListener {
    private InitModel model;
    private JPanel view;

    public DeleteNumberListener(InitModel model, JPanel view) {
        this.model = model;
        this.view = view;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (view instanceof SudokuView) {
            int row = model.getLastClickedRow();
            int col = model.getLastClickedCol();
            if (SudokuUtils.isValidPosition(row, col)) {
                model.getGrid()[row][col] = 0;
                view.repaint();
            } else {
                JOptionPane.showMessageDialog(null, "Please click on a cell first!");
            }
        }
        if (view instanceof InitView) {
            int row = model.getLastClickedRow();
            int col = model.getLastClickedCol();
            if (SudokuUtils.isValidPosition(row, col)) {
                model.getGrid()[row][col] = 0;
                view.repaint();
            } else {
                JOptionPane.showMessageDialog(null, "Please click on a cell first!");
            }
        }
    }
}
