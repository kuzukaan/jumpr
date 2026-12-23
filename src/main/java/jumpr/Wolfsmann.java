package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Zwischenboss in 2-3: der verfluchte Bruder von Gundi. Er ist schnell und springt weit. */
public class Wolfsmann extends Boss {

    private double laufzeit = 0;

    public Wolfsmann(double x, double unten) {
        super(x, unten - 96, 62, 96, 8, 135);
        maxSchaden = 3;
        sprungkraft = 640;
        sprungPause = 1.9;
    }

    @Override
    public String getName() {
        return "wolfsmann.name";
    }

    @Override
    public String getMusik() {
        return "musik_wolfsmann";
    }

    @Override
    public void bewege(Level level, Spieler spieler, double zeit) {
        super.bewege(level, spieler, zeit);
        laufzeit += zeit;
    }

    @Override
    public Geschoss schiesse(Spieler spieler) {
        return null;
    }

    @Override
    public void zeichne(GraphicsContext g) {
        if (istSichtbar()) {
            WuestenGrafik.zeichneWolfsmann(g, x, y, schautNachRechts(), laufzeit, aufBoden);
        }
    }
}
