package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Ein fliegendes Auge. Es fliegt in Wellen und kennt keine Schwerkraft. */
public class Flugauge extends Gegner {

    private static final double STRECKE = 120;

    private final double startX;
    private final double startY;
    private double flugzeit = 0;

    public Flugauge(double x, double y) {
        super(x, y, 38, 34, 90, 1);
        startX = x;
        startY = y;
    }

    @Override
    public void bewege(Level level, Spieler spieler, double zeit) {
        flugzeit += zeit;
        x += tempoX * zeit;
        if (Math.abs(x - startX) > STRECKE) {
            x = startX + Math.signum(x - startX) * STRECKE;
            tempoX = -tempoX;
        }
        // Der Sinus macht aus der geraden Linie eine Welle
        y = startY + Math.sin(flugzeit * 3) * 35;
    }

    @Override
    public void zeichne(GraphicsContext g) {
        MonsterGrafik.zeichneFlugauge(g, x, y, tempoX > 0, flugzeit);
    }
}
