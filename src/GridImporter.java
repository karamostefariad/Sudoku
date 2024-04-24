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
    private InitModel initModel;
    private JFrame parentFrame; // Ajout d'un parent JFrame

    public GridImporter(InitModel initModel, JFrame parentFrame) { // Modification du constructeur
        this.initModel = initModel;
        this.parentFrame = parentFrame;
    }

    public void importGridFromFile() {
        JFileChooser fileChooser = new JFileChooser();
        FileNameExtensionFilter filter = new FileNameExtensionFilter("Fichier grille", "gri");
        fileChooser.setFileFilter(filter);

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
}
