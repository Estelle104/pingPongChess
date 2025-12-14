package model;

public class Ball {
    double vitesse;
    double dx;
    double dy;
    double rayon;
    double angle;

    public Ball(double vitesse, double dx, double dy, double rayon, double angle) {
        this.vitesse = vitesse;
        this.dx = dx;
        this.dy = dy;
        this.rayon = rayon;
        this.angle = angle;
    }

    public Ball() {
    }

    public double getVitesse() {
        return vitesse;
    }
    public void setVitesse(double vitesse) {
        this.vitesse = vitesse;
    }
    public double getDx() {
        return dx;
    }
    public void setDx(double dx) {
        this.dx = dx;
    }
    public double getDy() {
        return dy;
    }
    public void setDy(double dy) {
        this.dy = dy;
    }
    public double getRayon() {
        return rayon;
    }
    public void setRayon(double rayon) {
        this.rayon = rayon;
    }
    public double getAngle() {
        return angle;
    }

    public void setAngle(double angle) {
        this.angle = angle;
    }

    public void calculerDirection() {
        dx = Math.cos(angle) * vitesse;
        dy = Math.sin(angle) * vitesse;
    }
    
}
