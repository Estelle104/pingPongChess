package affichage;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

// Classe principale pour lancer l'application
public class PingPongChess {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Échecs Ping-Pong");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1000, 600);
            
            MainPanel mainPanel = new MainPanel();
            frame.add(mainPanel);
            
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
