import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class AddNumberListener implements ActionListener {
    private JPanel view;
    private InitModel model;

    public AddNumberListener(JPanel view, InitModel model) {
        this.view = view;
        this.model = model;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (view instanceof InitView) {
            int row = model.getLastClickedRow();
            int col = model.getLastClickedCol();
            if (SudokuUtils.isValidPosition(row, col)) {
                String input = JOptionPane.showInputDialog("Enter a number (1-9):");
                if (input == null || input.isEmpty()) {
                    return;
                }
                int value;
                try {
                    value = Integer.parseInt(input);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Invalid input! Please enter a valid number.");
                    return;
                }
                if (!SudokuUtils.isValidNumber(value)) {
                    JOptionPane.showMessageDialog(null, "Invalid input! Please enter a number between 1 and 9.");
                    return;
                }
                if (!model.canPlaceNumber(row, col, value)) {
                    JOptionPane.showMessageDialog(null, "This number cannot be placed here due to conflicting placements.");
                    return;
                }
                model.getGrid()[row][col] = value;
                view.repaint();
            } else {
                JOptionPane.showMessageDialog(null, "Please click on a cell first!");
            }
        }
        if (view instanceof SudokuView) {
            int row = model.getLastClickedRow();
            int col = model.getLastClickedCol();
            if (SudokuUtils.isValidPosition(row, col)) {
                String input = JOptionPane.showInputDialog("Enter a number (1-9):");
                if (input == null || input.isEmpty()) {
                    return;
                }
                int value;
                try {
                    value = Integer.parseInt(input);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Invalid input! Please enter a valid number.");
                    return;
                }
                if (!SudokuUtils.isValidNumber(value)) {
                    JOptionPane.showMessageDialog(null, "Invalid input! Please enter a number between 1 and 9.");
                    return;
                }
                if (!model.canPlaceNumber(row, col, value)) {
                    JOptionPane.showMessageDialog(null, "This number cannot be placed here due to conflicting placements.");
                    return;
                }
                model.getGrid()[row][col] = value;
                view.repaint();
            } else {
                JOptionPane.showMessageDialog(null, "Please click on a cell first!");
            }
        }
    }
}
