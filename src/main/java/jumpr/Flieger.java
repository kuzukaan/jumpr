package jumpr;

/** Oberklasse für Monster mit Flügeln: Sie fliegen in Wellen hin und her und kennen keine Schwerkraft. */
public abstract class Flieger extends Gegner {

    private static final double WURFWEITE = 360;
    private static final double WURF_PAUSE = 3.2;

    private final double startX;
    private final double mitteY;
    private final double strecke;
    private final double wellenhoehe;
    protected double flugzeit = 0;
    private double zeitBisWurf = 1;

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
        zeitBisWurf -= zeit;
    }

    /** Wirft etwas auf die Figur, wenn sie nah genug ist und die Pause vorbei ist. Sonst null. */
    protected Geschoss wirf(Spieler spieler, Geschoss.Art art) {
        if (zeitBisWurf > 0 || Math.abs(spieler.x - x) > WURFWEITE) {
            return null;
        }
        zeitBisWurf = WURF_PAUSE;
        return new Geschoss(x + breite / 2, y + hoehe / 2, spieler, art);
    }
}
