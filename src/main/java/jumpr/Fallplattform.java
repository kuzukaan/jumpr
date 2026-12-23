package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Eine morsche Plattform: Kurz nach dem Betreten fällt sie nach unten. */
public class Fallplattform extends Plattform {

    private static final double HAELT = 0.9;
    private static final double KOMMT_ZURUECK = 3;

    private final double obenX;
    private final double obenY;
    /** Sekunden seit dem Betreten, 0 heißt unberührt. */
    private double zeitSeitBetreten = 0;

    public Fallplattform(double x, double y, Landschaft land) {
        super(x, y, 0, 0, land);
        obenX = x;
        obenY = y;
    }

    @Override
    public void betreten() {
        if (zeitSeitBetreten == 0) {
            zeitSeitBetreten = 0.001;
        }
    }

    @Override
    public void bewege(double zeit) {
        double neuY = y;
        if (zeitSeitBetreten > 0) {
            zeitSeitBetreten += zeit;
        }
        if (zeitSeitBetreten > KOMMT_ZURUECK) {
            zeitSeitBetreten = 0;
            neuY = obenY;
        } else if (zeitSeitBetreten > HAELT) {
            neuY = y + 350 * zeit;
        }
        setzePosition(obenX, neuY);
    }

    @Override
    public void zeichne(GraphicsContext g) {
        // Vor dem Fallen wackelt sie
        boolean wackelt = zeitSeitBetreten > 0 && zeitSeitBetreten < HAELT;
        double versatz = wackelt ? Math.sin(zeitSeitBetreten * 60) * 2 : 0;
        Grafik.zeichnePlattform(g, x + versatz, y, true, land);
    }
}
