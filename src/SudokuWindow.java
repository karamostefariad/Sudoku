import javax.swing.*;
import java.awt.*;

public class SudokuWindow extends JFrame {
    private SudokuView sudokuView;
    private InitModel initModel;
    private SudokuSolver sudokuSolver;
    private JLabel timerLabel;

    // Constructeur pour initialiser la fenêtre avec un objet InitModel
    public SudokuWindow(InitModel initModel) {
        this.initModel = initModel;

        setTitle("Sudoku Grid");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Initialisation de la vue et du solveur
        sudokuSolver = new SudokuSolver(initModel.getGrid());
        sudokuView = new SudokuView(initModel, sudokuSolver);

        // Ajout de la vue à la fenêtre
        getContentPane().add(sudokuView, BorderLayout.CENTER);

        // Initialisation du JLabel pour afficher le temps écoulé
        timerLabel = new JLabel("Temps: 0:00", SwingConstants.CENTER);
        initModel.setTimerLabel(timerLabel);
        getContentPane().add(timerLabel, BorderLayout.NORTH);

        pack();
        setLocationRelativeTo(null);

        // Démarrer le timer dès l'ouverture de la fenêtre
        initModel.startTimer();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            InitModel model = new InitModel();
            SudokuWindow window = new SudokuWindow(model);
            window.setVisible(true);
        });
    }
}
