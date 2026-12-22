package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Der Schlächter, ein Dämon mit zwei Macheten: verfolgt die Figur, springt und spuckt Feuer. */
public class Boss extends Gegner {

    public static final int MAX_LEBEN = 20;
    private static final double SICHTWEITE = 520;

    private boolean nachRechts = false;
    private double zeitBisSprung = 3;
    private double zeitBisFeuer = 2;
    private boolean spucktFeuer = false;

    public Boss(double x, double unten) {
        super(x, unten - 124, 104, 124, 0, MAX_LEBEN);
    }

    @Override
    public void bewege(Level level, Spieler spieler, double zeit) {
        falle(level, zeit);
        schutzZeit = Math.max(0, schutzZeit - zeit);
        spucktFeuer = false;
        if (!sieht(spieler)) {
            return;
        }

        // Mit halbem Leben wird er wütend: schneller und mehr Feuer
        double abstand = spieler.getX() + spieler.breite / 2 - (x + breite / 2);
        if (Math.abs(abstand) > 8) {
            nachRechts = abstand > 0;
            bewegeX(Math.signum(abstand) * (istWuetend() ? 105 : 75) * zeit, level);
        }

        zeitBisSprung -= zeit;
        if (zeitBisSprung <= 0 && aufBoden) {
            tempoY = -520;
            zeitBisSprung = 3;
        }
        zeitBisFeuer -= zeit;
        if (zeitBisFeuer <= 0) {
            spucktFeuer = true;
            zeitBisFeuer = istWuetend() ? 1.6 : 2.4;
        }
    }

    public boolean sieht(Spieler spieler) {
        return Math.abs(spieler.getX() - x) < SICHTWEITE;
    }

    public boolean istWuetend() {
        return leben <= MAX_LEBEN / 2;
    }

    public boolean spucktFeuer() {
        return spucktFeuer;
    }

    public Geschoss erstelleFeuerball() {
        return new Geschoss(nachRechts ? x + breite : x, y + hoehe - 48, nachRechts, Geschoss.Art.FEUERBALL);
    }

    @Override
    public void wirdGetroffen(int schaden) {
        super.wirdGetroffen(schaden);
        schutzZeit = 1;
    }

    public int getLeben() {
        return Math.max(0, leben);
    }

    @Override
    public void zeichne(GraphicsContext g) {
        if (istSichtbar()) {
            MonsterGrafik.zeichneSchlaechter(g, x, y, nachRechts, istWuetend(), zeitBisFeuer < 0.4);
        }
    }
}
