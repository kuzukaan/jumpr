package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Alles, was geradeaus fliegt und etwas trifft, zum Beispiel Feuerball, Rakete oder Energiewelle. */
public class Geschoss extends Objekt {

    public enum Art {

        FEUERBALL(230, 26, 1, true),
        SCHLEIM(190, 20, 1, true),
        SAND(170, 24, 1, true),
        SCHATTEN(190, 22, 1, true),
        LANZE(270, 54, 1, true),
        RAKETE(600, 26, Waffe.BAZOOKA.schaden, false),
        /** Die glühende Kugel aus dem Dämonenrevolver. */
        KUGEL(650, 24, Waffe.REVOLVER.schaden, false),
        /** Die Säure von Gundi. */
        SAEURE(480, 26, 2, false),
        /** Die blaue Welle aus den Händen, nur mit Superkraft. */
        ENERGIEWELLE(520, 60, 2, false);

        private final double tempo;
        private final double breite;
        private final int schaden;
        private final boolean vomGegner;

        Art(double tempo, double breite, int schaden, boolean vomGegner) {
            this.tempo = tempo;
            this.breite = breite;
            this.schaden = schaden;
            this.vomGegner = vomGegner;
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

    /** Fliegt genau dorthin, wo das Ziel beim Abschuss war. */
    public Geschoss(double startX, double startY, Objekt ziel, Art art) {
        super(startX - art.breite / 2, startY - 10, art.breite, 20);
        this.art = art;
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
        return art.vomGegner;
    }

    /** Ein Boss hält Energiewellen und Säure besser aus als andere Monster. */
    public int getSchaden(Gegner gegner) {
        if (gegner instanceof Satan && art == Art.RAKETE) {
            // Gegen Satan ist die Bazooka schwächer als das Götterschwert
            return 4;
        }
        boolean schwach = gegner instanceof Boss && art != Art.RAKETE && art != Art.KUGEL;
        return schwach ? 1 : art.schaden;
    }

    @Override
    public void zeichne(GraphicsContext g) {
        boolean nachRechts = tempoX > 0;
        double winkel = Math.toDegrees(Math.atan2(tempoY, tempoX));
        switch (art) {
            case FEUERBALL -> MonsterGrafik.zeichneFeuerball(g, x, y, nachRechts);
            case SCHLEIM -> MonsterGrafik.zeichneSchleim(g, x, y);
            case SAND -> WuestenGrafik.zeichneSandkugel(g, x, y);
            case SCHATTEN -> FinsterGrafik.zeichneSchatten(g, x, y);
            case LANZE -> WuestenGrafik.zeichneLanze(g, x + breite / 2, y + hoehe / 2, winkel);
            case SAEURE -> WuestenGrafik.zeichneSaeure(g, x, y, nachRechts);
            case KUGEL -> FigurenGrafik.zeichneKugel(g, x, y, nachRechts);
            case RAKETE -> FigurenGrafik.zeichneRakete(g, x, y, nachRechts);
            case ENERGIEWELLE -> FigurenGrafik.zeichneEnergiewelle(g, x + breite / 2, y + hoehe / 2, winkel);
        }
    }
}
