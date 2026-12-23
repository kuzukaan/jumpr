package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Ein Mensch, in dem ein Parasit steckt. Sieht er die Figur, rennt er auf sie zu. */
public class Parasit extends Gegner {

    private static final double SICHTWEITE = 190;

    private double laufzeit = 0;

    public Parasit(double x, double unten) {
        super(x, unten - 54, 32, 54, 55, 1);
    }

    @Override
    public void bewege(Level level, Spieler spieler, double zeit) {
        laufzeit += zeit;
        double abstand = spieler.x - x;
        boolean sieht = Math.abs(abstand) < SICHTWEITE && Math.abs(spieler.y - y) < 60;
        if (sieht && Math.abs(abstand) > 10) {
            tempoX = Math.signum(abstand) * 135;
        } else if (!sieht) {
            tempoX = Math.signum(tempoX) * 55;
        }
        super.bewege(level, spieler, zeit);
    }

    @Override
    public void zeichne(GraphicsContext g) {
        WuestenGrafik.zeichneParasit(g, x, y, tempoX > 0, laufzeit * Math.abs(tempoX) / 55);
    }
}
