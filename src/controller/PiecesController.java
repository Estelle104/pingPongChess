package controller;

import java.util.Vector;

import model.Pieces;

public class PiecesController {
    static final int CELL_SIZE = 70;

    private int pawnIndexTop = 0;
    private int pawnIndexBottom = 0;

    private int rookIndexTop = 0;
    private int rookIndexBottom = 0;

    // public void drawPieces(Vector<Pieces> pieces, int terrainWidth, int terrainHeight) {

    //     for (Pieces p : pieces) {

    //         int col = getColumn(p);
    //         int row = getRow(p, terrainHeight);

    //         p.setPosX(col * CELL_SIZE + 15);
    //         p.setPosY(row * CELL_SIZE + 15);
    //     }
    // }

    public void drawPieces(Vector<Pieces> pieces, int terrainWidth, int terrainHeight) {

        // reset compteurs (IMPORTANT)
        pawnIndexTop = pawnIndexBottom = 0;
        rookIndexTop = rookIndexBottom = 0;
    
        for (Pieces p : pieces) {
    
            int col = getColumn(p);
            int row = getRow(p);
    
            p.setPosX(col * CELL_SIZE + 15);
            p.setPosY(row * CELL_SIZE + 15);
        }
    }
    

    // private int getColumn(Pieces p) {

    //     switch (p.getTypePiece()) {
    //         case "Tour":
    //             return isLeftTour(p) ? 0 : 3;
    //         case "Roi":
    //             return 1;
    //         case "Reine":
    //             return 2;
    //         case "Pion":
    //             return getNextPawnColumn(p);
    //         default:
    //             return 0;
    //     }
    // }

    
    // private int getRow(Pieces p, int terrainHeight) {

    //     boolean isTop = p.getColor().equalsIgnoreCase("BLACK");
    
    //     if (p.getTypePiece().equals("Pion")) {
    //         return isTop ? 1 : 6;
    //     } else {
    //         return isTop ? 0 : 7;
    //     }
    // }
    private int getColumn(Pieces p) {

        boolean isBlack = p.getColor().equalsIgnoreCase("BLACK");
    
        switch (p.getTypePiece()) {
    
            case "Tour":
                return isBlack ? rookIndexTop++ * 3 : rookIndexBottom++ * 3;
    
            case "Roi":
                return isBlack ? 1 : 2;
    
            case "Reine":
                return isBlack ? 2 : 1;
    
            case "Pion":
                return isBlack ? pawnIndexTop++ : pawnIndexBottom++;
    
            default:
                return 0;
        }
    }
    
    private int getRow(Pieces p) {

        boolean isBlack = p.getColor().equalsIgnoreCase("BLACK");
    
        if (p.getTypePiece().equals("Pion")) {
            return isBlack ? 1 : 6;
        } else {
            return isBlack ? 0 : 7;
        }
    }
    
    

}
