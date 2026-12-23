package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Der letzte Gegner. Er spuckt drei Feuerbälle nacheinander. Ist er wütend, teleportiert er sich. */
public class Satan extends Boss {

    private static final double TELEPORT_PAUSE = 6;

    private double laufzeit = 0;
    private double zeitBisTeleport = TELEPORT_PAUSE;
    private int schuss = 0;

    public Satan(double x, double unten) {
        super(x, unten - 126, 84, 126, 24, 80);
        // Das Götterschwert ist die stärkste Waffe gegen ihn
        maxSchaden = Waffe.GOETTERSCHWERT.schaden;
        sprungkraft = 560;
    }

    @Override
    public String getName() {
        return "satan.name";
    }

    @Override
    public void bewege(Level level, Spieler spieler, double zeit) {
        super.bewege(level, spieler, zeit);
        laufzeit += zeit;
        if (istWuetend()) {
            zeitBisTeleport -= zeit;
        }
        if (zeitBisTeleport < 0) {
            // Er erscheint auf der anderen Seite der Figur
            zeitBisTeleport = TELEPORT_PAUSE;
            double neuX = x > spieler.x ? spieler.x - 330 : spieler.x + 330;
            x = Math.max(10, Math.min(level.breite() - breite - 10, neuX));
        }
    }

    @Override
    public Geschoss schiesse(Spieler spieler) {
        if (zeitBisFeuer > 0) {
            return null;
        }
        schuss++;
        zeitBisFeuer = schuss % 3 == 0 ? 2.4 : 0.45;
        return new Geschoss(schautNachRechts() ? x + breite : x, y + 30, spieler, Geschoss.Art.FEUERBALL);
    }

    @Override
    public void zeichne(GraphicsContext g) {
        // Vor und nach dem Teleport steht er in Flammen
        if (istWuetend() && (zeitBisTeleport < 0.7 || zeitBisTeleport > TELEPORT_PAUSE - 0.5)) {
            SzeneFeuer.zeichneSaeule(g, x + breite / 2, 80, 230, laufzeit);
        }
        if (istSichtbar()) {
            FinsterGrafik.zeichneSatan(g, x + breite / 2, y + hoehe, 1, schautNachRechts(), laufzeit);
        }
    }
}
