package affichage;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
class MainPanel extends JPanel {
    GridPanel gridPanel;
    JSlider speedSlider;

    public MainPanel() {
        setLayout(new BorderLayout());

        gridPanel = new GridPanel();
        add(gridPanel, BorderLayout.CENTER);

        // Panel bas pour les contrôles
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new FlowLayout());

        JLabel speedLabel = new JLabel("Vitesse du ballon :");
        controlPanel.add(speedLabel);

        speedSlider = new JSlider(1, 20, 5);
        speedSlider.setMajorTickSpacing(5);
        speedSlider.setMinorTickSpacing(1);
        speedSlider.setPaintTicks(true);
        speedSlider.setPaintLabels(true);
        controlPanel.add(speedSlider);

        JButton resetButton = new JButton("Réinitialiser Ballon");
        resetButton.addActionListener(e -> gridPanel.resetBall());
        controlPanel.add(resetButton);

        add(controlPanel, BorderLayout.SOUTH);

        // Lier la vitesse du slider à la vitesse du ballon
        speedSlider.addChangeListener(e -> gridPanel.setBallSpeed(speedSlider.getValue()));
    }
}
