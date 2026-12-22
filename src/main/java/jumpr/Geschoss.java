package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Fliegt geradeaus: Feuerball vom Boss, Rakete oder Energiewelle. */
public class Geschoss extends Objekt {

    public enum Art {

        FEUERBALL(230, 26, 1),
        RAKETE(600, 26, Waffe.BAZOOKA.schaden),
        /** Die blaue Welle aus den Händen, nur mit Superkraft. */
        ENERGIEWELLE(520, 60, 2);

        private final double tempo;
        private final double breite;
        private final int schaden;

        Art(double tempo, double breite, int schaden) {
            this.tempo = tempo;
            this.breite = breite;
            this.schaden = schaden;
        }
    }

    private final Art art;
    private final boolean nachRechts;

    /** startX ist die Stelle, an der das Geschoss losfliegt. */
    public Geschoss(double startX, double y, boolean nachRechts, Art art) {
        super(nachRechts ? startX : startX - art.breite, y, art.breite, 20);
        this.art = art;
        this.nachRechts = nachRechts;
    }

    public void bewege(double zeit) {
        x += (nachRechts ? art.tempo : -art.tempo) * zeit;
    }

    /** Steckt das Geschoss in einem Block oder ist es aus dem Level geflogen? */
    public boolean istWeg(Level level) {
        return level.istBlock((int) Math.floor((x + breite / 2) / Level.BLOCK),
                (int) Math.floor((y + hoehe / 2) / Level.BLOCK));
    }

    public boolean istVomBoss() {
        return art == Art.FEUERBALL;
    }

    public int getSchaden() {
        return art.schaden;
    }

    @Override
    public void zeichne(GraphicsContext g) {
        switch (art) {
            case FEUERBALL -> MonsterGrafik.zeichneFeuerball(g, x, y, nachRechts);
            case RAKETE -> FigurenGrafik.zeichneRakete(g, x, y, nachRechts);
            case ENERGIEWELLE -> FigurenGrafik.zeichneEnergiewelle(g, x, y, nachRechts);
        }
    }
}
