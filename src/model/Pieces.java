package model;

public class Pieces{
    int id;
    String typePiece;
    int vie;
    double width;
    double height;
    String color;
    double posX;
    double posY;


    public Pieces(int id, String typePiece, int vie, double width, double height, String color, double posX,
            double posY) {
        this.id = id;
        this.typePiece = typePiece;
        this.vie = vie;
        this.width = width;
        this.height = height;
        this.color = color;
        this.posX = posX;
        this.posY = posY;
    }

    public Pieces(int id, String typePiece, int vie, double width, double height, String color) {
        this.id = id;
        this.typePiece = typePiece;
        this.vie = vie;
        this.width = width;
        this.height = height;
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Pieces() {
    }
    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getTypePiece() {
        return typePiece;
    }
    public void setTypePiece(String typePiece) {
        this.typePiece = typePiece;
    }
    public int getVie() {
        return vie;
    }
    public void setVie(int vie) {
        this.vie = vie;
    }
    public double getWidth() {
        return width;
    }
    public void setWidth(double width) {
        this.width = width;
    }
    public double getHeight() {
        return height;
    }
    public void setHeight(double height) {
        this.height = height;
    }

    public double getPosX() {
        return posX;
    }

    public void setPosX(double posX) {
        this.posX = posX;
    }

    public double getPosY() {
        return posY;
    }

    public void setPosY(double posY) {
        this.posY = posY;
    }

    
}