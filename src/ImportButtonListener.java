import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Classe pour écouter le bouton d'importation de fichier.
 */
public class ImportButtonListener implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e) {
        // Utiliser la classe SaveGrid pour importer la grille à partir du fichier
        new SaveGrid(null).importGridFromFile();
    }
}
