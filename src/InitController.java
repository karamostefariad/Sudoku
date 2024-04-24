/**
 * La classe <code>InitController</code> représente le contrôleur associé à la fenêtre d'initialisation (<code>InitWindow</code>).
 * Elle est responsable de la gestion des interactions entre le modèle (<code>InitModel</code>) et la vue (<code>InitView</code>).
 * 
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class InitController {
    private InitModel model; // Le modèle associé au contrôleur
    private InitView view; // La vue associée au contrôleur

    /**
     * Constructeur de la classe <code>InitController</code>.
     * 
     * @param model Le modèle associé au contrôleur.
     * @param view La vue associée au contrôleur.
     * @param solver Le solveur de Sudoku associé au contrôleur.
     */
    public InitController(InitModel model, InitView view, SudokuSolver solver) {
        this.model = model;
        this.view = view;

        // Ajout d'un écouteur de clic de souris à la vue pour gérer les interactions utilisateur
        view.addMouseListener(new InitMouseClickListener(model, view));
    }
}
