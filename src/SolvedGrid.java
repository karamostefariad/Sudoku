import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SolvedGrid extends JFrame {
    private InitModel initModel;

    public SolvedGrid(InitModel initModel) {
        this.initModel = initModel;

        setTitle("Sudoku Solved");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());

        SudokuSolver solver = new SudokuSolver(initModel.getGrid());
        SudokuView view = new SudokuView(initModel, solver);

        mainPanel.add(view, BorderLayout.CENTER);

        JButton mainMenuButton = new JButton("Main Menu");
        mainMenuButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                MainMenu mainMenu = new MainMenu();
                mainMenu.setVisible(true);
            }
        });
        mainPanel.add(mainMenuButton, BorderLayout.SOUTH);

        add(mainPanel);
        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            InitModel model = new InitModel(); // Créez votre modèle ici si nécessaire
            SolvedGrid solvedGrid = new SolvedGrid(model);
            solvedGrid.setVisible(true);
        });
    }
}
