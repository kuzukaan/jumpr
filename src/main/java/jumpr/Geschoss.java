package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Fliegt geradeaus: Feuerball, Schleim, Rakete oder Energiewelle. */
public class Geschoss extends Objekt {

    public enum Art {

        FEUERBALL(230, 26, 1),
        SCHLEIM(240, 20, 1),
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
    private final double tempoX;
    private final double tempoY;

    /** startX ist die Stelle, an der das Geschoss losfliegt. */
    public Geschoss(double startX, double y, boolean nachRechts, Art art) {
        super(nachRechts ? startX : startX - art.breite, y, art.breite, 20);
        this.art = art;
        this.tempoX = nachRechts ? art.tempo : -art.tempo;
        this.tempoY = 0;
    }

    /** Schleim fliegt genau dorthin, wo das Ziel beim Werfen war. */
    public Geschoss(double startX, double startY, Objekt ziel) {
        super(startX - 10, startY - 10, Art.SCHLEIM.breite, 20);
        this.art = Art.SCHLEIM;
        double wegX = ziel.x + ziel.breite / 2 - startX;
        double wegY = ziel.y + ziel.hoehe / 2 - startY;
        double laenge = Math.hypot(wegX, wegY);
        this.tempoX = wegX / laenge * art.tempo;
        this.tempoY = wegY / laenge * art.tempo;
    }

    public void bewege(double zeit) {
        x += tempoX * zeit;
        y += tempoY * zeit;
    }

    /** Steckt das Geschoss in einem Block oder ist es aus dem Level geflogen? */
    public boolean istWeg(Level level) {
        return y > level.hoehe() || y < -300 || level.istBlock((int) Math.floor((x + breite / 2) / Level.BLOCK),
                (int) Math.floor((y + hoehe / 2) / Level.BLOCK));
    }

    public boolean istVomGegner() {
        return art == Art.FEUERBALL || art == Art.SCHLEIM;
    }

    public int getSchaden() {
        return art.schaden;
    }

    @Override
    public void zeichne(GraphicsContext g) {
        boolean nachRechts = tempoX > 0;
        switch (art) {
            case FEUERBALL -> MonsterGrafik.zeichneFeuerball(g, x, y, nachRechts);
            case SCHLEIM -> MonsterGrafik.zeichneSchleim(g, x, y);
            case RAKETE -> FigurenGrafik.zeichneRakete(g, x, y, nachRechts);
            case ENERGIEWELLE -> FigurenGrafik.zeichneEnergiewelle(g, x, y, nachRechts);
        }
    }
}
