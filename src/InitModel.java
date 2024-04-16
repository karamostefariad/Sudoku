/**
 * La classe <code>InitModel</code> est utilisée pour la le model de InitWindow.
 *  
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
import javax.swing.*;
import javax.swing.Timer;

public class InitModel {
    private int[][] grid;
    private int lastClickedRow = -1;
    private int lastClickedCol = -1;
    private Timer timer;
    private int secondsElapsed;
    private JLabel timerLabel;

    public InitModel() {
            this(new int[9][9]);
        }

    public InitModel(int[][] grid) {
        this.grid = grid;
        // Initialiser le timer
        timer = new Timer(1000, e -> {
            secondsElapsed++;
            // Calculer les minutes et les secondes
            int minutes = secondsElapsed / 60;
            int seconds = secondsElapsed % 60;
            // Mettre à jour le label du timer
            timerLabel.setText("Time: " + minutes + ":" + String.format("%02d", seconds));
        });
    }

    public int[][] getGrid() {
        return grid;
    }

    public int getLastClickedRow() {
        return lastClickedRow;
    }

    public int getLastClickedCol() {
        return lastClickedCol;
    }

    public void setLastClickedCell(int row, int col) {
        lastClickedRow = row;
        lastClickedCol = col;
    }

    public void initGrid(int[][] initialGrid) {
        if (initialGrid.length != 9 || initialGrid[0].length != 9) {
            throw new IllegalArgumentException("Initial grid must be a 9x9 array");
        }
        grid = initialGrid;
    }

    /** Méthode pour vérifier si un nombre peut être placé à une position donnée.
     * 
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
    public void startTimer() {
        timer.start();
    }

    public void setTimerLabel(JLabel timerLabel) {
        this.timerLabel = timerLabel;
    }
}
