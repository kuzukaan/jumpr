package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Zwischenboss in 2-2: Er taucht unter der Figur aus dem Sand auf, spuckt Sand und taucht wieder ab. */
public class Riesenwurm extends Boss {

    // Ablauf in Sekunden: Der Boden bebt, dann kommt er heraus, dann geht er wieder
    private static final double BEBEN = 1.6;
    private static final double OBEN_BIS = 5.2;
    private static final double RUNDE = 6.4;

    private final double heimX;
    private final double boden;
    private double runde = 0;
    /** 0 heißt ganz unter dem Sand, 1 heißt ganz draußen. */
    private double draussen = 0;

    public Riesenwurm(double x, double unten) {
        super(x, unten, 84, 118, 8, 0);
        maxSchaden = 4;
        heimX = x;
        boden = unten;
    }

    @Override
    public String getName() {
        return "wurm.name";
    }

    @Override
    public String getMusik() {
        return "musik_wurm";
    }

    @Override
    public void bewege(Level level, Spieler spieler, double zeit) {
        schutzZeit = Math.max(0, schutzZeit - zeit);
        if (!sieht(spieler)) {
            return;
        }
        zeitBisFeuer -= zeit;
        runde += zeit * (istWuetend() ? 1.3 : 1);
        if (runde > RUNDE) {
            runde = 0;
            // Er kommt dort heraus, wo die Figur gerade steht, aber nur in seiner Grube
            x = Math.max(heimX - 350, Math.min(heimX + 250, spieler.x - 25));
        }
        double soll = runde > BEBEN && runde < OBEN_BIS ? 1 : 0;
        double schritt = zeit * 3;
        draussen += Math.max(-schritt, Math.min(schritt, soll - draussen));
        y = boden - hoehe * draussen;
    }

    /** Unter dem Sand kann man ihn nicht treffen. */
    @Override
    public boolean istAktiv() {
        return super.istAktiv() && draussen > 0.5;
    }

    @Override
    public Geschoss schiesse(Spieler spieler) {
        if (zeitBisFeuer > 0 || draussen < 1) {
            return null;
        }
        zeitBisFeuer = 2.2;
        double maul = spieler.x > x + breite / 2 ? x + breite + 10 : x - 10;
        return new Geschoss(maul, y + 45, spieler, Geschoss.Art.SAND);
    }

    @Override
    public void zeichne(GraphicsContext g) {
        WuestenGrafik.zeichneStaub(g, x + breite / 2, boden, runde < BEBEN + 0.3 || draussen < 1 ? runde : 0);
        if (draussen > 0 && istSichtbar()) {
            WuestenGrafik.zeichneRiesenwurm(g, x + breite / 2, boden, draussen, runde);
        }
    }
}
