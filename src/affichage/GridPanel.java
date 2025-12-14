package affichage;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;

public class GridPanel extends JPanel {

    private int rows = 4; // 2x2 blocs pour chaque joueur
    private int cols = 4;
    private int cellWidth = 80;
    private int cellHeight = 80;
    private int separation = 20; // ligne centrale

    public GridPanel() {
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Dessin des grilles du haut (joueur 1)
        g.setColor(Color.LIGHT_GRAY);
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                int x = col * cellWidth;
                int y = row * cellHeight;
                g.drawRect(x, y, cellWidth, cellHeight);
            }
        }

        // Ligne de séparation
        g.setColor(Color.BLACK);
        g.fillRect(0, rows * cellHeight, cols * cellWidth, separation);

        // Dessin des grilles du bas (joueur 2)
        g.setColor(Color.LIGHT_GRAY);
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                int x = col * cellWidth;
                int y = rows * cellHeight + separation + row * cellHeight;
                g.drawRect(x, y, cellWidth, cellHeight);
            }
        }
    }

    // Gestion du clic
    public void handleClick(int clickX, int clickY) {
        int totalHeight = rows * cellHeight * 2 + separation;

        if (clickY < rows * cellHeight) {
            System.out.println("Zone joueur 1");
        } else if (clickY > rows * cellHeight + separation) {
            System.out.println("Zone joueur 2");
        } else {
            System.out.println("Sur la ligne de séparation");
        }

        // Ici tu peux vérifier si le clic est valide pour le joueur courant
        // sinon afficher indication "au tour de l'autre joueur"
    }

    public int getCellWidth() { return cellWidth; }
    public int getCellHeight() { return cellHeight; }
    public int getSeparation() { return separation; }
    public int getRows() {
        return rows;
    }
    
    public int getCols() {
        return cols;
    }
    
}
