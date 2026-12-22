package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Ein Gegner, der hin und her läuft und bei einem Treffer besiegt ist. */
public class Gegner extends Figur {

    protected double tempoX = -70;

    public Gegner(double x, double y) {
        this(x, y, 34, 28);
    }

    protected Gegner(double x, double y, double breite, double hoehe) {
        super(x, y, breite, hoehe);
    }

    public void bewege(Level level, Spieler spieler, double zeit) {
        falle(level, zeit);
        boolean wand = bewegeX(tempoX * zeit, level);
        if (wand || amAbgrund(level)) {
            tempoX = -tempoX;
        }
    }

    /** Ist vor den Füßen kein Boden mehr? */
    private boolean amAbgrund(Level level) {
        int spalte = tempoX > 0 ? spalteRechts() : spalteLinks();
        return aufBoden && !level.istBlock(spalte, zeileUnten() + 1);
    }

    /** Ein Treffer von oben. Gibt true zurück, wenn der Gegner besiegt ist. */
    public boolean wirdGetroffen() {
        return true;
    }

    /** Kann der Gegner gerade verletzen und verletzt werden? */
    public boolean istAktiv() {
        return true;
    }

    @Override
    public void zeichne(GraphicsContext g) {
        Grafik.zeichneGegner(g, x, y);
    }
}
