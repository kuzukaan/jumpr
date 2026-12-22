package jumpr;

/** Oberklasse für Monster mit Flügeln: Sie fliegen in Wellen hin und her und kennen keine Schwerkraft. */
public abstract class Flieger extends Gegner {

    private final double startX;
    private final double mitteY;
    private final double strecke;
    private final double wellenhoehe;
    protected double flugzeit = 0;

    protected Flieger(double x, double mitteY, double breite, double hoehe, double tempo,
            double strecke, double wellenhoehe) {
        super(x, mitteY, breite, hoehe, tempo, 1);
        this.startX = x;
        this.mitteY = mitteY;
        this.strecke = strecke;
        this.wellenhoehe = wellenhoehe;
    }

    @Override
    public void bewege(Level level, Spieler spieler, double zeit) {
        flugzeit += zeit;
        x += tempoX * zeit;
        if (Math.abs(x - startX) > strecke) {
            x = startX + Math.signum(x - startX) * strecke;
            tempoX = -tempoX;
        }
        // Der Sinus macht aus der geraden Linie eine Welle
        y = mitteY + Math.sin(flugzeit * 3) * wellenhoehe;
    }
}
