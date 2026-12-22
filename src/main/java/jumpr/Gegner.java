package jumpr;

/** Oberklasse für alle Monster: hin und her laufen, Treffer einstecken. */
public abstract class Gegner extends Figur {

    protected double tempoX;
    protected int leben;
    protected double schutzZeit = 0;

    protected Gegner(double x, double y, double breite, double hoehe, double tempo, int leben) {
        super(x, y, breite, hoehe);
        this.tempoX = -tempo;
        this.leben = leben;
    }

    public void bewege(Level level, Spieler spieler, double zeit) {
        schutzZeit = Math.max(0, schutzZeit - zeit);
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

    /** Trifft das Monster die Figur, ohne sie zu berühren? Das kann nur, wer eine Waffe hat. */
    public boolean trifftMitWaffe(Spieler spieler) {
        return false;
    }

    /** Schießt oder wirft das Monster gerade etwas? Sonst null. */
    public Geschoss schiesse(Spieler spieler) {
        return null;
    }

    public void wirdGetroffen(int schaden) {
        leben -= schaden;
        schutzZeit = 0.35;
    }

    public boolean istBesiegt() {
        return leben <= 0;
    }

    /** Direkt nach einem Treffer kann ein Monster kurz nichts machen. */
    public boolean istAktiv() {
        return schutzZeit == 0;
    }

    /** Nach einem Treffer blinkt das Monster. */
    protected boolean istSichtbar() {
        return (int) (schutzZeit * 12) % 2 == 0;
    }
}
