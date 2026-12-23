package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Ein fliegendes Auge. Es wirft Schleim auf die Figur. */
public class Flugauge extends Flieger {

    public Flugauge(double x, double y) {
        super(x, y, 38, 34, 70, 120, 25);
    }

    @Override
    public Geschoss schiesse(Spieler spieler) {
        return wirf(spieler, Geschoss.Art.SCHLEIM);
    }

    @Override
    public void zeichne(GraphicsContext g) {
        MonsterGrafik.zeichneFlugauge(g, x, y, tempoX > 0, flugzeit);
    }
}
