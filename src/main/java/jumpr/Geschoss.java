package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Fliegt geradeaus: ein Feuerball vom Boss oder eine Rakete aus der Bazooka. */
public class Geschoss extends Objekt {

    private final double tempo;
    private final boolean vomBoss;

    public Geschoss(double x, double y, boolean nachRechts, boolean vomBoss) {
        super(x, y, 26, 20);
        double schnell = vomBoss ? 230 : 600;
        this.tempo = nachRechts ? schnell : -schnell;
        this.vomBoss = vomBoss;
    }

    public void bewege(double zeit) {
        x += tempo * zeit;
    }

    /** Steckt das Geschoss in einem Block oder ist es aus dem Level geflogen? */
    public boolean istWeg(Level level) {
        return level.istBlock((int) Math.floor((x + breite / 2) / Level.BLOCK),
                (int) Math.floor((y + hoehe / 2) / Level.BLOCK));
    }

    public boolean istVomBoss() {
        return vomBoss;
    }

    @Override
    public void zeichne(GraphicsContext g) {
        if (vomBoss) {
            MonsterGrafik.zeichneFeuerball(g, x, y, tempo > 0);
        } else {
            FigurenGrafik.zeichneRakete(g, x, y, tempo > 0);
        }
    }
}
