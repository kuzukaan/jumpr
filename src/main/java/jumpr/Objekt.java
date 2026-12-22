package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Alles, was im Level einen Platz hat: Position, Größe und Berührung. */
public abstract class Objekt {

    protected double x;
    protected double y;
    protected final double breite;
    protected final double hoehe;

    protected Objekt(double x, double y, double breite, double hoehe) {
        this.x = x;
        this.y = y;
        this.breite = breite;
        this.hoehe = hoehe;
    }

    /** Zwei Rechtecke berühren sich, wenn sie sich in x und in y überschneiden. */
    public boolean beruehrt(Objekt anderes) {
        return x < anderes.x + anderes.breite && x + breite > anderes.x
                && y < anderes.y + anderes.hoehe && y + hoehe > anderes.y;
    }

    public abstract void zeichne(GraphicsContext g);

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}
