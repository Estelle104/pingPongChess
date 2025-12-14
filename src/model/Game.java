package model;

import java.util.Vector;

public class Game {
    Vector<Players> allPlayers;
    Players winner;

    public Game() {
    }
    public Vector<Players> getAllPlayers() {
        return allPlayers;
    }
    public void setAllPlayers(Vector<Players> allPlayers) {
        this.allPlayers = allPlayers;
    }
    public Players getWinner() {
        return winner;
    }
    public void setWinner(Players winner) {
        this.winner = winner;
    }
    

    public boolean verifierRoi() {
        for (Players player : allPlayers) {
            // on cherche le roi dans les pièces du joueur
            boolean roiVivant = false;
            for (Pieces p : player.getPieces()) {
                if ("Roi".equalsIgnoreCase(p.getTypePiece()) && p.getVie() > 0) {
                    roiVivant = true;
                    break;
                }
            }
    
            // Si le roi est mort
            if (!roiVivant) {
                // L'autre joueur gagne
                for (Players autre : allPlayers) {
                    if (autre != player) {
                        winner = autre;
                        break;
                    }
                }
                return true; // la partie est terminée
            }
        }
    
        return false; // tous les rois sont vivants → la partie continue
    }
    
    
}
