package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Der Boss von Welt 2: ein Wurm mit zwei Köpfen, auf dem der Wüstenritter sitzt. */
public class Weltenboss extends Boss {

    private double laufzeit = 0;
    private int schuss = 0;

    public Weltenboss(double x, double unten) {
        super(x, unten - 112, 140, 112, 18, 50);
        maxSchaden = 4;
        sprungkraft = 0;
    }

    @Override
    public String getName() {
        return "weltenboss.name";
    }

    @Override
    public void bewege(Level level, Spieler spieler, double zeit) {
        super.bewege(level, spieler, zeit);
        laufzeit += zeit;
    }

    /** Die Köpfe spucken abwechselnd Sand, jeder dritte Schuss ist eine Lanze vom Ritter. */
    @Override
    public Geschoss schiesse(Spieler spieler) {
        if (zeitBisFeuer > 0) {
            return null;
        }
        zeitBisFeuer = istWuetend() ? 1.2 : 1.8;
        schuss++;
        if (schuss % 3 == 0) {
            return new Geschoss(x + breite / 2, y - 20, spieler, Geschoss.Art.LANZE);
        }
        double maul = schuss % 3 == 1 ? x - 10 : x + breite + 10;
        return new Geschoss(maul, y + 30, spieler, Geschoss.Art.SAND);
    }

    @Override
    public void zeichne(GraphicsContext g) {
        if (istSichtbar()) {
            WuestenGrafik.zeichneWeltenboss(g, x + breite / 2, y + hoehe, schautNachRechts(), laufzeit);
        }
    }
}
