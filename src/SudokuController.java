public class SudokuController {
    private InitModel model;
    private SudokuView view;
    private SudokuSolver solver;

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
