import javax.swing.*;

/**
 * La classe <code>InitModel</code> représente le modèle associé à la fenêtre d'initialisation et de réalisation (<code>InitWindow</code>, <code>SudokuWindow</code>) du Sudoku.
 * Elle gère les données et la logique métier de l'application, telles que la grille de Sudoku, les cellules initiales, le temps écoulé, etc.
 * 
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class InitModel {
    private int[][] grid; // La grille de Sudoku
    private boolean[][] initialCells; // Matrice pour marquer les cellules initiales
    private int lastClickedRow = -1; // Dernière ligne cliquée
    private int lastClickedCol = -1; // Dernière colonne cliquée
    private long startTimeNano; // Temps de début en nanosecondes
    private JLabel timerLabel; // Étiquette pour afficher le temps écoulé
    private Timer timer; // Timer pour mesurer le temps écoulé

    /**
     * Constructeur de la classe <code>InitModel</code> avec une grille vide.
     */
    public InitModel() {
            this(new int[9][9]); // Appel du constructeur surchargé avec une grille vide
        }

    /**
     * Constructeur de la classe <code>InitModel</code> avec une grille spécifiée.
     * 
     * @param grid La grille de Sudoku.
     */
    public InitModel(int[][] grid) {
        this.grid = grid;
        initialCells = new boolean[9][9]; // Initialisation de la matrice des cellules initiales
        markInitialCells(); // Appel de la méthode pour marquer les cellules initiales
    }

    /**
     * Récupère la grille de Sudoku.
     * 
     * @return La grille de Sudoku.
     */
    public int[][] getGrid() {
        return grid;
    }

    /**
     * Récupère le numéro de la dernière ligne cliquée.
     * 
     * @return Le numéro de la dernière ligne cliquée.
     */
    public int getLastClickedRow() {
        return lastClickedRow;
    }

    /**
     * Récupère le numéro de la dernière colonne cliquée.
     * 
     * @return Le numéro de la dernière colonne cliquée.
     */
    public int getLastClickedCol() {
        return lastClickedCol;
    }

    /**
     * Définit la dernière cellule cliquée.
     * 
     * @param row La ligne de la cellule cliquée.
     * @param col La colonne de la cellule cliquée.
     */
    public void setLastClickedCell(int row, int col) {
        lastClickedRow = row;
        lastClickedCol = col;
    }

    /**
     * Initialise la grille avec une grille initiale spécifiée.
     * 
     * @param initialGrid La grille initiale de Sudoku.
     * @throws IllegalArgumentException Si la grille initiale n'est pas de taille 9x9.
     */
    public void initGrid(int[][] initialGrid) {
        if (initialGrid.length != 9 || initialGrid[0].length != 9) {
            throw new IllegalArgumentException("La grille initiale doit être une aire de 9x9");
        }
        grid = initialGrid;
    }

    /** Méthode pour vérifier si un nombre peut être placé à une position donnée.
     * 
     * @param row La ligne de la position.
     * @param col La colonne de la position.
     * @param number Le nombre à placer.
     * @return Si oui ou non le nombre peut être placé.
     */
    public boolean canPlaceNumber(int row, int col, int number) {
        // Vérifier la ligne
        for (int j = 0; j < 9; j++) {
            if (grid[row][j] == number) {
                return false;
            }
        }
        // Vérifier la colonne
        for (int i = 0; i < 9; i++) {
            if (grid[i][col] == number) {
                return false;
            }
        }
        // Vérifier la région
        int regionRowStart = (row / 3) * 3;
        int regionColStart = (col / 3) * 3;
        for (int i = regionRowStart; i < regionRowStart + 3; i++) {
            for (int j = regionColStart; j < regionColStart + 3; j++) {
                if (grid[i][j] == number) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Résout automatiquement le Sudoku.
     * 
     * @return Si le Sudoku a été résolu ou non.
     */
    public boolean solveAutomatically() {
        // Recherche d'une case vide dans la grille
        int[] emptyCell = findEmptyCell();
        if (emptyCell == null) {
            // La grille est remplie, donc le Sudoku est résolu
            stopTimer();
            return true;
        }

        int row = emptyCell[0];
        int col = emptyCell[1];

        // Essayez de placer un nombre de 1 à 9 dans la case vide
        for (int number = 1; number <= 9; number++) {
            if (canPlaceNumber(row, col, number)) {
                // Placez le nombre dans la case
                grid[row][col] = number;

                // Résolvez récursivement le reste de la grille
                if (solveAutomatically()) {
                    // Si la grille est résolue à partir de cette position, retournez true
                    return true;
                }

                // Si la grille ne peut pas être résolue à partir de cette position avec ce nombre, réinitialisez la case
                grid[row][col] = 0;
            }
        }

        // Si aucun nombre ne fonctionne à cette position, retournez false pour déclencher la rétrogradation
        return false;
    }

    /**
     * Trouve la première case vide dans la grille.
     * 
     * @return Les coordonnées de la première case vide sous forme de tableau {row, col}.
     */
    private int[] findEmptyCell() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (grid[i][j] == 0) {
                    return new int[]{i, j};
                }
            }
        }
        return null; // Aucune case vide trouvée
    }

    /**
     * Démarre le timer pour mesurer le temps écoulé.
     */
    public void startTimer() {
        startTimeNano = System.nanoTime(); // Enregistrer le temps de début
        Timer timer = new Timer(1000, e -> {
            long elapsedTimeNano = System.nanoTime() - startTimeNano; // Calculer le temps écoulé en nanosecondes
            long elapsedTimeSeconds = elapsedTimeNano / 1_000_000_000; // Convertir les nanosecondes en secondes
            long minutes = elapsedTimeSeconds / 60; // Calculer les minutes
            long seconds = elapsedTimeSeconds % 60; // Calculer les secondes restantes
            timerLabel.setText("Temps: " + minutes + " minute(s) " + seconds + " seconde(s)");   
        });
        timer.start();
    } 
    
    /**
     * Arrête le timer.
     */
    public void stopTimer() {
        if (timer != null && timer.isRunning()) {
            timer.stop();
        }
    }

    /**
     * Définit l'étiquette du timer.
     * 
     * @param timerLabel L'étiquette pour afficher le temps écoulé.
     */
    public void setTimerLabel(JLabel timerLabel) {
        this.timerLabel = timerLabel;
    }

    /**
     * Marque les cellules initiales dans la grille.
     */
    private void markInitialCells() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (grid[i][j] != 0) {
                    initialCells[i][j] = true; // Marquer les cellules initiales comme true
                }
            }
        }
    }

    /**
     * Vérifie si une cellule donnée est une cellule initiale.
     * 
     * @param row La ligne de la cellule.
     * @param col La colonne de la cellule.
     * @return Si la cellule est initiale ou non.
     */
    public boolean isInitialCell(int row, int col) {
        return initialCells[row][col]; // Méthode pour vérifier si une cellule est initiale
    }
    
}
