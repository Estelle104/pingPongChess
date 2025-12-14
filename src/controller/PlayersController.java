package controller;

import java.util.Vector;

import model.Pieces;


public class PlayersController {
    public void drawPiecesP1(Vector<Pieces> pieces, int terrainWidth, int terrainHeight) {

        int spacingX = terrainWidth / (pieces.size() + 1); // espace horizontal
        int posY = terrainHeight - 120; // position verticale du joueur 1

        int index = 1;
        for (Pieces p : pieces) {
            int posX = spacingX * index;

            p.setPosX(posX);
            p.setPosY(posY);

            index++;
        }
    }

    public void drawPiecesP2(Vector<Pieces> pieces, int terrainWidth, int terrainHeight) {

        int spacingX = terrainWidth / (pieces.size() + 1); // espace horizontal
        int posY = 50; // position verticale du joueur 2
    
        int index = 1;
        for (Pieces p : pieces) {
            int posX = spacingX * index;
    
            p.setPosX(posX);
            p.setPosY(posY);
    
            index++;
        }
    }

    
}
