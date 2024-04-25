import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.*;

/**
 * La classe <code>SaveGrid</code> est utilisée pour importer ou sauvegarder une grille pour la phase d'initialisation.
 * Elle permet à l'utilisateur d'importer ou de sauvegarder une grille de Sudoku à partir ou vers un fichier.
 *  
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class SaveGrid extends JFrame {
    private InitModel initModel; // Le modèle d'initialisation associé à l'instance de la classe

    /**
     * Constructeur de la classe <code>SaveGrid</code>.
     * 
     * @param initModel Le modèle d'initialisation associé à l'instance de la classe.
     */
    public SaveGrid(InitModel initModel) {
        this.initModel = initModel;
    }

    /**
     * Méthode pour sauvegarder la grille dans un fichier.
     * Elle ouvre une boîte de dialogue pour permettre à l'utilisateur de choisir l'emplacement et le nom du fichier.
     */
    public void saveGridToFile() {
        JFileChooser fileChooser = new JFileChooser();
        FileNameExtensionFilter filter = new FileNameExtensionFilter("File grille", "gri");
        fileChooser.setFileFilter(filter);
        File workingDirectory = new File(System.getProperty("user.dir"));
        fileChooser.setCurrentDirectory(workingDirectory);
        JPanel panel = new JPanel();
        int returnValue = fileChooser.showSaveDialog(panel);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            saveToFile(fileChooser.getSelectedFile());
        }
    }

    /**
     * Méthode pour sauvegarder la grille dans un fichier spécifié.
     * 
     * @param file Le fichier dans lequel sauvegarder la grille.
     */
    private void saveToFile(File file) {
        int v = 0;
        try (FileOutputStream fichier = new FileOutputStream(file);
             DataOutputStream flux = new DataOutputStream(fichier)) {

            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 9; j++) {
                    int actuVal = this.initModel.getGrid()[i][j];
                    v = (v * 10) - actuVal;
                }
                flux.writeInt(-v);
                v = 0;
            }
            dispose(); // Fermeture de la fenêtre après la sauvegarde
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Fichier inéxistant.", "Erreur", JOptionPane.ERROR_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Lecture fichier impossible.", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
        // Ajout de l'extension ".gri" au nom du fichier
        String filePath = file.getAbsolutePath();
        if (!filePath.toLowerCase().endsWith(".gri")) {
            File newFile = new File(filePath + ".gri");
            if (file.renameTo(newFile)) {
                file = newFile;
            } else {
                JOptionPane.showMessageDialog(null, "Impossible de renommer le fichier avec l'extension .gri.", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Méthode principale pour lancer l'application.
     * 
     * @param args Les arguments de la ligne de commande (non utilisés ici).
     */
    public static void main(String[] args) {
        // Utilisation de SwingUtilities pour assurer que la création de l'interface graphique est effectuée dans l'EDT
        SwingUtilities.invokeLater(() -> {
            InitModel model = new InitModel();
            new SaveGrid(model);
        });
    }
}
