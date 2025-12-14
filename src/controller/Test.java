package controller;

import java.util.Vector;

import model.Ball;
import model.Pieces;
import model.ResultatTour;

public class Test {
    
    public ResultatTour simulerTrajet(Vector<Pieces> pieces, Ball ball,
            double startX, double startY,
            int terrainWidth, int terrainHeight) {

        double x = startX;
        double y = startY;

        while (true) {

            x += ball.getDx();
            y += ball.getDy();

            // Mur vertical → rebond, le tour continue
            if (x <= 0 || x >= terrainWidth) {
                ball.setDx(-ball.getDx());
            }

            // Mur horizontal → fin du tour
            if (y <= 0 || y >= terrainHeight) {
                return ResultatTour.MUR_HORIZONTAL;
            }

            // Collision avec une pièce → fin du tour
            for (Pieces p : pieces) {
                if (x >= p.getPosX() &&
                        x <= p.getPosX() + p.getWidth() &&
                        y >= p.getPosY() &&
                        y <= p.getPosY() + p.getHeight()) {

                    p.setVie(p.getVie() - 1);
                    return ResultatTour.PIECE_TOUCHEE;
                }
            }
        }
    }

}
