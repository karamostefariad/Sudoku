/**
 * La classe <code>SaveGrid</code> est utilisée pour importer ou sauvegarder une grille pour la phase d'initialisation.
 *  
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
import javax.swing.*;
import java.io.*;
import java.util.Arrays;
import java.awt.Window;

public class SaveGrid extends JFrame {
    private InitModel initModel;

    public SaveGrid(InitModel initModel) {
        this.initModel = initModel;

    }

    public void saveGridToFile() {
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showSaveDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            saveToFile(file);
        }
    }

    private void saveToFile(File file) {
    try (PrintWriter writer = new PrintWriter(file)) {
        int[][] grid = initModel.getGrid();
        for (int i = 0; i < 9; i++) {
            int[] row = grid[i];
            StringBuilder line = new StringBuilder();
            for (Integer num : row) { // Utiliser Integer au lieu de int pour permettre la comparaison à null
                if (num == null) { // Vérifier si la valeur est null
                    line.append('0');
                } else {
                    line.append(num);
                }
            }
            writer.println(line.toString());
        }
        JOptionPane.showMessageDialog(this, "Grid saved successfully!");
        closeGridWindow();
    } catch (IOException ex) {
        JOptionPane.showMessageDialog(this, "Error saving grid: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}

private void closeGridWindow() {
    Window[] windows = Window.getWindows();
    for (Window window : windows) {
        window.dispose(); // Fermer toutes les fenêtres
    }
    MainMenu mainMenu = new MainMenu(); // Instancier MainMenu
    mainMenu.setVisible(true); // Afficher MainMenu
}

    public void importGridFromFile() {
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
                    InitModel model = new InitModel(grid); // Créer un objet InitModel avec la grille importée
                    JFrame window = new InitWindow(model); // Passer l'objet InitModel à InitWindow
                    window.setVisible(true); // Afficher la fenêtre InitWindow
                    JOptionPane.showMessageDialog(this, "Grid imported successfully!");
                } else {
                    throw new IOException("Incomplete grid");
                }
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error importing grid: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            InitModel model = new InitModel();
            new SaveGrid(model);
        });
    }
}