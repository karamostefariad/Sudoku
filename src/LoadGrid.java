import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Arrays;

public class LoadGrid extends JFrame {
    private InitModel initModel;

    public LoadGrid() {
        setTitle("Load Grid");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new GridLayout(1, 1));

        JButton importButton = new JButton("Import File");
        importButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                importGridFromFile();
            }
        });
        mainPanel.add(importButton);

        add(mainPanel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void importGridFromFile() {
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                int[][] grid = new int[9][9];
                String line;
                int row = 0;
                while ((line = reader.readLine()) != null && row < 9) {
                    line = line.trim();
                    if (line.length() <= 9) {
                        int[] rowData = new int[9];
                        Arrays.fill(rowData, 0); // Remplir avec des zéros par défaut
                        for (int i = 0; i < line.length(); i++) {
                            char ch = line.charAt(i);
                            if (ch >= '0' && ch <= '9') {
                                rowData[9 - line.length() + i] = Character.getNumericValue(ch);
                            } else {
                                throw new IOException("Invalid character in grid: " + ch);
                            }
                        }
                        grid[row] = rowData;
                        row++;
                    } else {
                        throw new IOException("Invalid line length: " + line.length());
                    }
                }
                if (row == 9) {
                    initModel = new InitModel(grid); // Créer un objet SudokuModel avec la grille importée
                    ChooseMethod chooseMethod = new ChooseMethod(initModel); // Passer la grille chargée à ChooseMethod
                    chooseMethod.setVisible(true);
                    dispose(); // Fermer la fenêtre LoadGrid
                } else {
                    throw new IOException("Incomplete grid");
                }
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error importing grid: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoadGrid());
    }
}
