package affichage;

import java.util.Vector;

import model.Pieces;

public class PlacementPieces {

    public static void placerPieces(Vector<Pieces> pieces, GridPanel grid, boolean enHaut) {
        int startY = enHaut ? 0 : grid.getRows() * grid.getCellHeight() + grid.getSeparation();
        int x = 0;
        int y = startY;

        int compteurCol = 0;
        for (Pieces p : pieces) {
            p.setPosX(x);
            p.setPosY(y);

            compteurCol++;
            x += grid.getCellWidth();

            if (compteurCol >= grid.getCols()) {
                compteurCol = 0;
                x = 0;
                y += grid.getCellHeight();
            }
        }
    }
}
