import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

/**
 * Classe pour écouter le bouton d'ajout de nombres incertains.
 */
public class AddUncertainListener implements ActionListener {
    private InitModel model;
    private SudokuView view;

    public AddUncertainListener(InitModel model, SudokuView view) {
        this.model = model;
        this.view = view;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int row = model.getLastClickedRow();
        int col = model.getLastClickedCol();
        if (SudokuUtils.isValidPosition(row, col)) {
            int[] values = new int[4];
            for (int i = 0; i < 4; i++) {
                String input = JOptionPane.showInputDialog("Enter uncertain number " + (i + 1) + " (1-9, 0 to stop):");
                int value = Integer.parseInt(input);
                if (value == 0) {
                    break;
                }
                if (!SudokuUtils.isValidNumber(value)) {
                    JOptionPane.showMessageDialog(null, "Invalid input! Please enter valid numbers (1-9).");
                    return;
                }
                values[i] = value;
            }

            // Ajout des nombres incertains à la case spécifiée
            for (int i = 0; i < 4; i++) {
                model.getGrid()[row][col] |= (values[i] << (i * 4));
            }
            view.repaint();
        } else {
            JOptionPane.showMessageDialog(null, "Please click on a cell first!");
        }
    }
}
