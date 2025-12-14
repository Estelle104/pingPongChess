package affichage;

import javax.swing.JPanel;

import model.Pieces;

import java.awt.*;
import java.util.Vector;

public class PiecesPanel extends JPanel {

    private GridPanel gridPanel;
    private Vector<Pieces> allPieces; // toutes les pièces des deux joueurs

    public PiecesPanel(GridPanel gridPanel) {
        this.gridPanel = gridPanel;
        this.allPieces = new Vector<>();
    }

    public void setAllPieces(Vector<Pieces> pieces) {
        this.allPieces = pieces;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (Pieces p : allPieces) {
            g.setColor(p.getColor().equalsIgnoreCase("WHITE") ? Color.WHITE : Color.BLACK);
            g.fillRect((int) p.getPosX(), (int) p.getPosY(), (int) p.getWidth(), (int) p.getHeight());
            g.setColor(Color.RED);
            g.drawString(String.valueOf(p.getVie()), (int) (p.getPosX() + p.getWidth()/2), (int) (p.getPosY() + p.getHeight()/2));
        }
    }
}

