/**
 * La classe <code>SudokuController</code> est utilisée pour contrôler les interactions entre le modèle (InitModel),
 * la vue (SudokuView) et le solveur (SudokuSolver) dans l'application Sudoku.
 * Elle gère notamment l'ajout d'un écouteur de clic de souris à la vue et l'ajout de l'écouteur d'événements pour le bouton "Fini".
 * 
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class SudokuController {
    private InitModel model; // Le modèle d'initialisation associé au contrôleur
    private SudokuView view; // La vue SudokuView associée au contrôleur
    private SudokuSolver solver; // Le solveur Sudoku associé au contrôleur

    /**
     * Constructeur de la classe <code>SudokuController</code>.
     * 
     * @param model Le modèle d'initialisation du Sudoku.
     * @param view La vue SudokuView associée au contrôleur.
     * @param solver Le solveur Sudoku utilisé pour résoudre le Sudoku.
     */
    public SudokuController(InitModel model, SudokuView view, SudokuSolver solver) {
        this.model = model;
        this.view = view;
        this.solver = solver;

        // Ajout d'un écouteur de clic de souris à la vue
        view.addMouseListener(new SudokuMouseClickListener(model, view));

        // Ajout de l'écouteur d'événements pour le bouton "Solve"
        view.addSolveListener(new SolveListener(model, view, solver));
    }
}
