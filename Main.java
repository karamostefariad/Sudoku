import javax.swing.*;
import java.awt.*;
import java.io.File;

public class Main {
    public static void main(String[] args) {
        JFrame f = new JFrame("Sudoku Game");
        f.setSize(1000, 800);
        f.setLocation(100, 100);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        SudokuGrid sudokuGrid = new SudokuGrid();
        f.add(sudokuGrid);

        f.setVisible(true);
    }
}
