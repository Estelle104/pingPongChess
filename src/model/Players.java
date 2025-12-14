package model;

import java.util.Vector;
public class Players {

    private String name;
    private Vector<Pieces> pieces;

    public Players(String name) {
        this.name = name;
        this.pieces = new Vector<>();
    }

    public Players() {
        this.pieces = new Vector<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Vector<Pieces> getPieces() {
        return pieces;
    }

    public void setPieces(Vector<Pieces> pieces) {
        this.pieces = pieces;
    }

    public void addPiece(Pieces piece) {
        this.pieces.add(piece);
    }

    //Supprimer piece
    public void removePiece(Pieces piece) {
        this.pieces.remove(piece);
    }

    public void retirerPiecesMortes() {
        for (Pieces p : new Vector<>(pieces)) {
            if (p.getVie() <= 0) {
                removePiece(p);
            }
        }
    }
    
}
