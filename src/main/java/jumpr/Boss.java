package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Der Schlächter, ein Dämon mit zwei Macheten: verfolgt die Figur, springt und spuckt Feuer. */
public class Boss extends Gegner {

    private static final double SICHTWEITE = 700;

    private final int maxLeben;
    private final double lauftempo;
    private boolean nachRechts = false;
    private double zeitBisSprung = 3;
    private double zeitBisFeuer = 2;

    public Boss(double x, double unten) {
        this(x, unten - 124, 104, 124, 20, 75);
    }

    protected Boss(double x, double y, double breite, double hoehe, int leben, double lauftempo) {
        super(x, y, breite, hoehe, 0, leben);
        this.maxLeben = leben;
        this.lauftempo = lauftempo;
    }

    /** Der Name für den Lebensbalken, als Schlüssel für die Texte. */
    public String getName() {
        return "boss.name";
    }

    @Override
    public void bewege(Level level, Spieler spieler, double zeit) {
        falle(level, zeit);
        schutzZeit = Math.max(0, schutzZeit - zeit);
        if (!sieht(spieler)) {
            return;
        }

        // Mit halbem Leben wird er wütend: schneller und mehr Feuer
        double abstand = spieler.getX() + spieler.breite / 2 - (x + breite / 2);
        if (Math.abs(abstand) > 8) {
            nachRechts = abstand > 0;
            bewegeX(Math.signum(abstand) * (istWuetend() ? lauftempo + 30 : lauftempo) * zeit, level);
        }

        zeitBisSprung -= zeit;
        if (zeitBisSprung <= 0 && aufBoden) {
            tempoY = -520;
            zeitBisSprung = 3;
        }
        zeitBisFeuer -= zeit;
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
        super.wirdGetroffen(schaden);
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
