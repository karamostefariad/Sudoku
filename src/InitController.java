/**
 * La classe <code>IniController</code> est utilisée pour le controller de InitWindow.
 *  
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class InitController {
    private InitModel model;
    private InitView view;

    public InitController(InitModel model, InitView view, SudokuSolver solver) { // Prend un SudokuSolver en paramètre
        this.model = model;
        this.view = view;

        // Ajout d'un écouteur de clic de souris à la vue
        view.addMouseListener(new InitMouseClickListener(model, view));
    }
}
