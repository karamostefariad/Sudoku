import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class SudokuGrid extends JPanel {
    private int[][] grid;
    private int lastClickedRow = -1;
    private int lastClickedCol = -1;
    private int cellSize = 50;
    private int margin = 20;
    private final int[][] initialGrid = {
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9}
    };

    public SudokuGrid() {
        this.grid = new int[9][9];
        initializeGrid();

        JButton addNumberButton = new JButton("Add Number");
        addNumberButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = lastClickedRow;
                int col = lastClickedCol;
                if (isValidPosition(row, col)) {
                    int value = Integer.parseInt(JOptionPane.showInputDialog("Enter a number (1-9):"));
                    if (isValidNumber(value)) {
                        grid[row][col] = value;
                        repaint();
                    } else {
                        JOptionPane.showMessageDialog(null, "Invalid input! Please enter a number between 1 and 9.");
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Please click on a cell first!");
                }
            }
        });

        JButton addUncertainButton = new JButton("Add Uncertain Numbers");
        addUncertainButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = lastClickedRow;
                int col = lastClickedCol;
                if (isValidPosition(row, col)) {
                    int[] values = new int[4];
                    for (int i = 0; i < 4; i++) {
                        String input = JOptionPane.showInputDialog("Enter uncertain number " + (i + 1) + " (1-9, 0 to stop):");
                        int value = Integer.parseInt(input);
                        if (value == 0) {
                            break;
                        }
                        if (!isValidNumber(value)) {
                            JOptionPane.showMessageDialog(null, "Invalid input! Please enter valid numbers (1-9).");
                            return;
                        }
                        values[i] = value;
                    }

                    for (int i = 0; i < 4; i++) {
                        grid[row][col] |= (values[i] << (i * 4));
                    }
                    repaint();
                } else {
                    JOptionPane.showMessageDialog(null, "Please click on a cell first!");
                }
            }
        });
        
        JButton solveButton = new JButton("Solve");
        solveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SudokuSolver solver = new SudokuSolver(grid);
                if (solver.solve()) {
                    repaint();
                } else {
                    JOptionPane.showMessageDialog(null, "No solution exists for this Sudoku!");
                }
            }
        });

        setLayout(new BorderLayout());
        JPanel buttonPanel = new JPanel(new GridLayout(3, 1));
        buttonPanel.add(addNumberButton);
        buttonPanel.add(addUncertainButton);
        buttonPanel.add(solveButton);
        add(buttonPanel, BorderLayout.EAST);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int mouseX = e.getX();
                int mouseY = e.getY();
                int clickedRow = (mouseY - margin) / cellSize;
                int clickedCol = (mouseX - margin) / cellSize;

                if (isValidPosition(clickedRow, clickedCol)) {
                    lastClickedRow = clickedRow;
                    lastClickedCol = clickedCol;
                    repaint();
                }
            }
        });
    }

    public void initializeGrid() {
        // Copy the initialized values into the main grid
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                grid[i][j] = initialGrid[i][j];
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Color the clicked cell gray
        if (lastClickedRow != -1 && lastClickedCol != -1) {
            g.setColor(Color.GRAY);
            g.fillRect(margin + lastClickedCol * cellSize + 1, margin + lastClickedRow * cellSize + 1, cellSize - 1, cellSize - 1);
        }

        // Draw the grid cells
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                int value = grid[i][j];
                g.setColor(Color.BLACK);
                g.drawRect(margin + j * cellSize, margin + i * cellSize, cellSize, cellSize);
                if (value != 0) {
                    if (value < 10) {
                        g.drawString(String.valueOf(value), margin + j * cellSize + cellSize / 2, margin + i * cellSize + cellSize / 2);
                    } else {
                        for (int k = 0; k < 4; k++) {
                            int digit = (value >> (k * 4)) & 0xF;
                            if (digit != 0) {
                                g.drawString(String.valueOf(digit), margin + j * cellSize + cellSize / 4 + (k % 2) * cellSize / 2, margin + i * cellSize + cellSize / 4 + (k / 2) * cellSize / 2);
                            }
                        }
                    }
                }
            }
        }

        // Draw grid lines
        g.setColor(Color.BLACK);
        for (int i = 0; i <= 9; i++) {
            if (i % 3 == 0) {
                g.drawLine(margin, margin + i * cellSize, margin + 9 * cellSize, margin + i * cellSize);
                g.drawLine(margin + i * cellSize, margin, margin + i * cellSize, margin + 9 * cellSize);
            }
        }

        // Distinguish 3x3 squares
        g.setColor(Color.BLUE);
        for (int i = 0; i <= 9; i += 3) {
            g.drawLine(margin, margin + i * cellSize, margin + 9 * cellSize, margin + i * cellSize);
            g.drawLine(margin + i * cellSize, margin, margin + i * cellSize, margin + 9 * cellSize);
        }
    }

    private boolean isValidPosition(int row, int col) {
        return row >= 0 && row < 9 && col >= 0 && col < 9;
    }

    private boolean isValidNumber(int value) {
        return value >= 1 && value <= 9;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Sudoku Grid");
            SudokuGrid sudokuGrid = new SudokuGrid();
            frame.add(sudokuGrid);
            frame.setSize(1000, 800);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}
