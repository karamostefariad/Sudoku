/**
 * La classe <code>InitWindow</code> est utilisée pour créer la fenêtre d'initialisation du sudoku.
 *  
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
import javax.swing.*;
import java.awt.*;

public class InitWindow extends JFrame {
    private InitView initView;
    private InitModel initModel;
    private SudokuSolver sudokuSolver;

    // Constructeur pour initialiser la fenêtre avec un objet InitModel
    public InitWindow(InitModel initModel) {
        this.initModel = initModel;

        setTitle("Sudoku Grid");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Initialisation de la vue et du solveur
        sudokuSolver = new SudokuSolver(initModel.getGrid());
        initView = new InitView(initModel, sudokuSolver);

        // Ajout de la vue à la fenêtre
        getContentPane().add(initView, BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            InitModel model = new InitModel();
            new InitWindow(model).setVisible(true);
        });
    }
}
