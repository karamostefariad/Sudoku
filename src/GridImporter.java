import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.*;

/**
 * La classe <code>GridImporter</code> est utilisée pour importer une grille à partir d'un fichier.
 *  
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class GridImporter {
    
    private InitModel initModel; // Le modèle d'initialisation pour stocker la grille importée
    private JFrame parentFrame; // Le JFrame parent utilisé pour le dialogue de choix de fichier

    /**
     * Constructeur de la classe <code>GridImporter</code>.
     * 
     * @param initModel Le modèle d'initialisation où la grille importée sera stockée.
     * @param parentFrame Le JFrame parent à utiliser pour le dialogue de choix de fichier.
     */
    public GridImporter(InitModel initModel, JFrame parentFrame) {
        this.initModel = initModel;
        this.parentFrame = parentFrame;
    }

    /**
     * Méthode pour importer une grille à partir d'un fichier.
     */
    public void importGridFromFile() {
        JFileChooser fileChooser = new JFileChooser();
        FileNameExtensionFilter filter = new FileNameExtensionFilter("Fichier grille", "gri");
        fileChooser.setFileFilter(filter);
        File workingDirectory = new File(System.getProperty("user.dir"));
        fileChooser.setCurrentDirectory(workingDirectory);

        int result = fileChooser.showOpenDialog(parentFrame); // Utilisation du parent JFrame

        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try {
                FileInputStream fichier = new FileInputStream(file);
                DataInputStream flux = new DataInputStream(fichier);

                int valeur[] = new int[9];
                int valeur_en_fin[][] = new int[9][9];

                int valeur_actuelle = 0;

                for (int i = 0; i < 9; i++) {
                    valeur[i] = flux.readInt();
                }
                flux.close();

                for (int i = 0; i < 9; i++) {
                    for (int j = 8; j >= 0; j--) {
                        valeur_actuelle = valeur[i];

                        valeur_actuelle = valeur_actuelle % 10;
                        valeur[i] = (valeur[i] - valeur_actuelle) / 10;

                        valeur_en_fin[i][j] = valeur_actuelle;
                        this.initModel.getGrid()[i][j] = valeur_actuelle;
                        initModel = new InitModel(valeur_en_fin);
                    }
                    valeur_actuelle = 0;
                }

                ChooseMethod chooseMethod = new ChooseMethod(initModel);
                chooseMethod.setVisible(true);
                parentFrame.dispose(); // Fermeture du parent JFrame

            } catch (FileNotFoundException e) {
                JOptionPane.showMessageDialog(parentFrame, "Fichier non trouvé", "Erreur", JOptionPane.ERROR_MESSAGE);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(parentFrame, "Erreur de lecture du fichier", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Méthode alternative pour importer une grille à partir d'un fichier avec une boîte de dialogue JOptionPane.
     */
    public void importGridWithOptionPane() {
        JFileChooser fileChooser = new JFileChooser();
        FileNameExtensionFilter filter = new FileNameExtensionFilter("Fichier grille", "gri");
        fileChooser.setFileFilter(filter);
        File workingDirectory = new File(System.getProperty("user.dir"));
        fileChooser.setCurrentDirectory(workingDirectory);

        int result = fileChooser.showOpenDialog(parentFrame); // Utilisation du parent JFrame

        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try {
                FileInputStream fichier = new FileInputStream(file);
                DataInputStream flux = new DataInputStream(fichier);

                int valeur[] = new int[9];
                int valeur_en_fin[][] = new int[9][9];

                int valeur_actuelle = 0;

                for (int i = 0; i < 9; i++) {
                    valeur[i] = flux.readInt();
                }
                flux.close();

                for (int i = 0; i < 9; i++) {
                    for (int j = 8; j >= 0; j--) {
                        valeur_actuelle = valeur[i];

                        valeur_actuelle = valeur_actuelle % 10;
                        valeur[i] = (valeur[i] - valeur_actuelle) / 10;

                        valeur_en_fin[i][j] = valeur_actuelle;
                    }
                }

                if (initModel != null) {
                    initModel.initGrid(valeur_en_fin);
                } else {
                    initModel = new InitModel(valeur_en_fin);
                }

                InitModel model = new InitModel(valeur_en_fin); // Créer un objet InitModel avec la grille importée
                JFrame window = new InitWindow(model); // Passer l'objet InitModel à InitWindow
                window.setVisible(true); // Afficher la fenêtre InitWindow
                JOptionPane.showMessageDialog(parentFrame, "Grille importée avec succès!");

            } catch (FileNotFoundException e) {
                JOptionPane.showMessageDialog(parentFrame, "Fichier non trouvé", "Erreur", JOptionPane.ERROR_MESSAGE);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(parentFrame, "Erreur de lecture du fichier", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
