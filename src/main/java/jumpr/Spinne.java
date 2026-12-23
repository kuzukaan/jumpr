package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Eine Dämonenspinne. Kommt die Figur nah, springt sie auf sie zu. */
public class Spinne extends Gegner {

    private static final double SICHTWEITE = 170;
    private static final double SPRUNG_PAUSE = 2;

    private double laufzeit = 0;
    private double zeitBisSprung = 0;

    public Spinne(double x, double unten) {
        super(x, unten - 36, 56, 36, 95, 1);
    }

    @Override
    public void bewege(Level level, Spieler spieler, double zeit) {
        laufzeit += zeit;
        zeitBisSprung -= zeit;
        double abstand = spieler.x - x;
        if (aufBoden && zeitBisSprung <= 0 && Math.abs(abstand) < SICHTWEITE) {
            tempoX = Math.abs(tempoX) * (abstand > 0 ? 1 : -1);
            tempoY = -470;
            zeitBisSprung = SPRUNG_PAUSE;
        }
        super.bewege(level, spieler, zeit);
    }

    @Override
    public void zeichne(GraphicsContext g) {
        WuestenGrafik.zeichneSpinne(g, x, y, tempoX > 0, laufzeit);
    }
}
