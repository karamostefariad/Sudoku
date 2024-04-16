import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainMenu extends JFrame {
    public MainMenu() {
        setTitle("Main Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new GridLayout(1, 3));

        JButton createGridButton = new JButton("Create Grid");
        createGridButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createGrid();
            }
        });
        mainPanel.add(createGridButton);

        JButton playButton = new JButton("Play");
        playButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                play();
            }
        });
        mainPanel.add(playButton);

        JButton quitButton = new JButton("Quit");
        quitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                quitGame();
            }
        });
        mainPanel.add(quitButton);

        add(mainPanel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void createGrid() {
        // Appeler la classe CreateGrid
        CreateGrid createGrid = new CreateGrid();
        createGrid.setVisible(true);
        dispose();
    }

    private void play() {
        // Appeler la classe LoadGrid pour importer la grille
        LoadGrid loadGrid = new LoadGrid();
        loadGrid.setVisible(true);
        dispose();
    }

    private void quitGame() {
        // Quitter le jeu
        System.exit(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainMenu());
    }
}
