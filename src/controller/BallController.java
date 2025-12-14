package controller;

import java.util.Vector;

import model.Ball;
import model.Pieces;
import model.ResultatTour;
import java.awt.Point;


public class BallController {

    public ResultatTour avancerDUnPas(
            Vector<Pieces> pieces,
            Ball ball,
            Point position,
            int terrainWidth,
            int terrainHeight) {
        position.x += ball.getDx();
        position.y += ball.getDy();

        if (position.x <= 0 || position.x >= terrainWidth) {
            ball.setDx(-ball.getDx());
        }

        if (position.y <= 0 || position.y >= terrainHeight) {
            return ResultatTour.MUR_HORIZONTAL;
        }

        for (Pieces p : pieces) {
            if (position.x >= p.getPosX() &&
                    position.x <= p.getPosX() + p.getWidth() &&
                    position.y >= p.getPosY() &&
                    position.y <= p.getPosY() + p.getHeight()) {

                p.setVie(p.getVie() - 1);
                return ResultatTour.PIECE_TOUCHEE;
            }
        }

        return null; // le tour continue
    }

    public void reinitialiserLancement(Ball ball) {
        // On réinitialise la vitesse et l'angle
        ball.setVitesse(0);
        ball.setAngle(0);
    
        // On réinitialise la direction
        ball.setDx(0);
        ball.setDy(0);
    
        // Optionnel : si tu gardes un point de départ
        // Point position = null ou nouvelle valeur
    }
    

}
