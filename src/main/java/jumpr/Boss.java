package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Der Schlächter, ein Dämon mit zwei Macheten: verfolgt die Figur, springt und spuckt Feuer. */
public class Boss extends Gegner {

    private static final double SICHTWEITE = 700;

    private final int maxLeben;
    private final double lauftempo;
    private boolean nachRechts = false;
    private double zeitBisSprung = 3;
    protected double zeitBisFeuer = 2;
    /** Unterklassen können andere Werte setzen. */
    protected double sprungkraft = 520;
    protected double sprungPause = 3;

    public Boss(double x, double unten) {
        this(x, unten - 124, 104, 124, 20, 75);
    }

    /** So viel verliert er höchstens bei einem Treffer. Gegen starke Bosse reicht eine Rakete nicht. */
    protected int maxSchaden = 1000;

    protected Boss(double x, double y, double breite, double hoehe, int leben, double lauftempo) {
        super(x, y, breite, hoehe, 0, leben);
        this.maxLeben = leben;
        this.lauftempo = lauftempo;
    }

    /** Der Name für den Lebensbalken, als Schlüssel für die Texte. */
    public String getName() {
        return "boss.name";
    }

    /** Die eigene Musik im Kampf. Bei null spielt die Musik vom Level weiter. */
    public String getMusik() {
        return null;
    }

    @Override
    public void bewege(Level level, Spieler spieler, double zeit) {
        falle(level, zeit);
        schutzZeit = Math.max(0, schutzZeit - zeit);
        if (!sieht(spieler)) {
            return;
        }

        // Mit halbem Leben wird er wütend: schneller und mehr Feuer
        laufeZu(spieler, istWuetend() ? lauftempo + 30 : lauftempo, level, zeit);

        zeitBisSprung -= zeit;
        if (zeitBisSprung <= 0 && aufBoden) {
            tempoY = -sprungkraft;
            zeitBisSprung = sprungPause;
        }
        zeitBisFeuer -= zeit;
    }

    protected void laufeZu(Spieler spieler, double tempo, Level level, double zeit) {
        double abstand = spieler.getX() + spieler.breite / 2 - (x + breite / 2);
        if (Math.abs(abstand) > 8) {
            nachRechts = abstand > 0;
            bewegeX(Math.signum(abstand) * tempo * zeit, level);
        }
    }

    @Override
    public Geschoss schiesse(Spieler spieler) {
        if (zeitBisFeuer > 0) {
            return null;
        }
        zeitBisFeuer = istWuetend() ? 1.5 : 2.2;
        return new Geschoss(nachRechts ? x + breite : x, y + hoehe - 48, nachRechts, Geschoss.Art.FEUERBALL);
    }

    public boolean sieht(Spieler spieler) {
        return Math.abs(spieler.getX() - x) < SICHTWEITE;
    }

    public boolean istWuetend() {
        return leben <= maxLeben / 2;
    }

    protected boolean schautNachRechts() {
        return nachRechts;
    }

    @Override
    public void wirdGetroffen(int schaden) {
        super.wirdGetroffen(Math.min(schaden, maxSchaden));
        schutzZeit = 1;
    }

    /** Von 1 (volles Leben) bis 0 (besiegt). */
    public double getLebensAnteil() {
        return Math.max(0, (double) leben / maxLeben);
    }

    @Override
    public void zeichne(GraphicsContext g) {
        if (istSichtbar()) {
            MonsterGrafik.zeichneSchlaechter(g, x, y, nachRechts, istWuetend(), zeitBisFeuer < 0.4);
        }
    }
}
