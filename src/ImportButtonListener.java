import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * La classe <code>ImportButtonListener</code> définit un écouteur pour le bouton d'importation de fichier.
 * Cet écouteur est utilisé pour déclencher l'importation d'une grille à partir d'un fichier.
 * 
 * @version 1.0
 * @author Matéo Siuda
 * @author Riad Kara-Mostefa
 */
public class ImportButtonListener implements ActionListener {

    /**
     * Méthode invoquée lorsqu'un événement d'action est déclenché par le bouton d'importation.
     * Cette méthode déclenche l'importation d'une grille à partir d'un fichier en utilisant la classe SaveGrid.
     * 
     * @param e L'événement d'action qui a été déclenché.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        // Utiliser la classe SaveGrid pour importer la grille à partir du fichier
        new SaveGrid(null).importGridFromFile();
    }
}
