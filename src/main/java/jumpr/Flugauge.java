package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Ein fliegendes Auge. Es wirft Schleim auf die Figur. */
public class Flugauge extends Flieger {

    private static final double WURFWEITE = 360;
    private static final double WURF_PAUSE = 3.2;

    private double zeitBisWurf = 1;

    public Flugauge(double x, double y) {
        super(x, y, 38, 34, 70, 120, 25);
    }

    @Override
    public void bewege(Level level, Spieler spieler, double zeit) {
        super.bewege(level, spieler, zeit);
        zeitBisWurf -= zeit;
    }

    @Override
    public Geschoss schiesse(Spieler spieler) {
        if (zeitBisWurf > 0 || Math.abs(spieler.x - x) > WURFWEITE) {
            return null;
        }
        zeitBisWurf = WURF_PAUSE;
        return new Geschoss(x + breite / 2, y + hoehe / 2, spieler, Geschoss.Art.SCHLEIM);
    }

    @Override
    public void zeichne(GraphicsContext g) {
        MonsterGrafik.zeichneFlugauge(g, x, y, tempoX > 0, flugzeit);
    }
}
