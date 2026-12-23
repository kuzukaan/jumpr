package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Zwischenboss in 3-2: ein schwarzer Ritter. Er holt aus und stürmt mit seinem Speer nach vorne. */
public class Ritter extends Boss {

    private static final double REICHWEITE = 55;

    // Ablauf in Sekunden: laufen, ausholen, zustoßen
    private static final double LAUFEN_BIS = 2.2;
    private static final double AUSHOLEN_BIS = 2.9;
    private static final double RUNDE = 3.4;

    private double runde = 0;
    private double laufzeit = 0;

    public Ritter(double x, double unten) {
        super(x, unten - 104, 66, 104, 9, 70);
        maxSchaden = 4;
    }

    @Override
    public String getName() {
        return "ritter.name";
    }

    @Override
    public String getMusik() {
        return "musik_ritter";
    }

    @Override
    public void bewege(Level level, Spieler spieler, double zeit) {
        falle(level, zeit);
        schutzZeit = Math.max(0, schutzZeit - zeit);
        if (!sieht(spieler)) {
            return;
        }
        runde += zeit * (istWuetend() ? 1.25 : 1);
        if (runde > RUNDE) {
            runde = 0;
        }
        if (runde < LAUFEN_BIS) {
            laufzeit += zeit;
            laufeZu(spieler, 80, level, zeit);
        } else if (stuermt()) {
            bewegeX((schautNachRechts() ? 430 : -430) * zeit, level);
        }
    }

    private boolean stuermt() {
        return runde > AUSHOLEN_BIS;
    }

    @Override
    public boolean trifftMitWaffe(Spieler spieler) {
        double abstand = schautNachRechts() ? spieler.x - (x + breite) : x - (spieler.x + spieler.breite);
        return stuermt() && istAktiv() && abstand > -10 && abstand < REICHWEITE
                && spieler.y + spieler.hoehe > y + 35;
    }

    @Override
    public Geschoss schiesse(Spieler spieler) {
        return null;
    }

    @Override
    public void zeichne(GraphicsContext g) {
        if (istSichtbar()) {
            double stoss = stuermt() ? 34 : runde > LAUFEN_BIS ? -16 : 0;
            FinsterGrafik.zeichneRitter(g, x, y, schautNachRechts(), Math.sin(laufzeit * 7), stoss);
        }
    }
}
