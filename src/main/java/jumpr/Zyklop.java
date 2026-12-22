package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Ein grauer Riese mit einem Auge. Ist die Figur nah, holt er aus und schlägt mit dem Schwert zu. */
public class Zyklop extends Gegner {

    private static final double SICHTWEITE = 85;
    private static final double REICHWEITE = 42;

    // Ablauf eines Schlags in Sekunden
    private static final double AUSHOLEN = 0.45;
    private static final double SCHLAGEN = 0.2;
    private static final double PAUSE = 1.2;

    /** Sekunden seit dem Ausholen. Am Anfang ist die Pause schon vorbei. */
    private double schlagZeit = PAUSE;

    public Zyklop(double x, double unten) {
        super(x, unten - 56, 38, 56, 80, 1);
    }

    @Override
    public void bewege(Level level, Spieler spieler, double zeit) {
        schlagZeit += zeit;
        if (schlagZeit > PAUSE && istNah(spieler, SICHTWEITE)) {
            // Zur Figur drehen und ausholen
            tempoX = Math.abs(tempoX) * (spieler.x > x ? 1 : -1);
            schlagZeit = 0;
        }
        // Beim Schlagen bleibt er stehen
        if (schlagZeit > AUSHOLEN + SCHLAGEN) {
            super.bewege(level, spieler, zeit);
        }
    }

    private boolean istNah(Spieler spieler, double weite) {
        double abstand = Math.max(spieler.x - (x + breite), x - (spieler.x + spieler.breite));
        return abstand < weite && spieler.y < y + hoehe && spieler.y + spieler.hoehe > y;
    }

    private boolean schlaegt() {
        return schlagZeit > AUSHOLEN && schlagZeit < AUSHOLEN + SCHLAGEN;
    }

    @Override
    public boolean trifftMitWaffe(Spieler spieler) {
        boolean schautHin = spieler.x > x == tempoX > 0;
        return schlaegt() && schautHin && istNah(spieler, REICHWEITE);
    }

    @Override
    public void zeichne(GraphicsContext g) {
        double winkel = 35;
        if (schlagZeit < AUSHOLEN) {
            winkel = -35;
        } else if (schlaegt()) {
            winkel = 95;
        }
        MonsterGrafik.zeichneZyklop(g, x, y, tempoX > 0, winkel);
    }
}
