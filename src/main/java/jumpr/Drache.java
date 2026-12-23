package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Zwischenboss in 3-3: ein schwarzer Drache mit einem Auge und riesigen Hörnern. Er fliegt und spuckt Feuer. */
public class Drache extends Boss {

    private double flugzeit = 0;

    public Drache(double x) {
        super(x, 240, 120, 92, 9, 95);
        maxSchaden = 3;
    }

    @Override
    public String getName() {
        return "drache.name";
    }

    @Override
    public String getMusik() {
        return "musik_drache";
    }

    @Override
    public void bewege(Level level, Spieler spieler, double zeit) {
        flugzeit += zeit;
        schutzZeit = Math.max(0, schutzZeit - zeit);
        // Er kommt immer wieder tief genug herunter, damit man auf ihn springen kann
        y = 290 + Math.sin(flugzeit * 1.5) * 64;
        if (sieht(spieler)) {
            zeitBisFeuer -= zeit;
            laufeZu(spieler, istWuetend() ? 120 : 90, level, zeit);
        }
    }

    @Override
    public Geschoss schiesse(Spieler spieler) {
        if (zeitBisFeuer > 0) {
            return null;
        }
        zeitBisFeuer = istWuetend() ? 1.4 : 2;
        return new Geschoss(schautNachRechts() ? x + breite : x, y + 45, spieler, Geschoss.Art.FEUERBALL);
    }

    @Override
    public void zeichne(GraphicsContext g) {
        if (istSichtbar()) {
            FinsterGrafik.zeichneDrache(g, x, y, schautNachRechts(), flugzeit, zeitBisFeuer < 0.4);
        }
    }
}
