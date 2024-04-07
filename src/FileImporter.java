import java.io.File;
import javax.swing.JFileChooser;
import javax.swing.JFrame;

public class FileImporter {
    public static File importFile(JFrame parent) {
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(parent);
        if (result == JFileChooser.APPROVE_OPTION) {
            return fileChooser.getSelectedFile();
        }
        return null;
    }
}
