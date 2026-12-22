package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Eine Plattform, die zwischen zwei Punkten hin und her fährt. */
public class Plattform extends Objekt {

    private static final double STRECKE = 4 * Level.BLOCK;

    private final double startX;
    private double tempo = 90;
    private double weg = 0;

    public Plattform(double x, double y) {
        super(x, y, 2 * Level.BLOCK, 16);
        startX = x;
    }

    public void bewege(double zeit) {
        double vorher = x;
        x += tempo * zeit;
        if (x > startX + STRECKE) {
            x = startX + STRECKE;
            tempo = -tempo;
        } else if (x < startX) {
            x = startX;
            tempo = -tempo;
        }
        weg = x - vorher;
    }

    /** So weit ist die Plattform im letzten Bild gefahren. */
    public double getWeg() {
        return weg;
    }

    @Override
    public void zeichne(GraphicsContext g) {
        Grafik.zeichnePlattform(g, x, y);
    }
}
