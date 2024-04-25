import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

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
     * Cette méthode déclenche l'importation d'une grille à partir d'un fichier en utilisant la classe GridImporter.
     * 
     * @param e L'événement d'action qui a été déclenché.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        // Utiliser la classe GridImporter pour importer la grille à partir du fichier avec JOptionPane
        JFrame parentFrame = (JFrame) SwingUtilities.getRoot((Component) e.getSource());
        new GridImporter(null, parentFrame).importGridWithOptionPane();
        parentFrame.dispose(); // Fermeture de la fenêtre parente
    }
}
