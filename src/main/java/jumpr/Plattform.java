package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Eine Plattform, die hin und her oder auf und ab fährt. */
public class Plattform extends Objekt {

    private static final double TEMPO = 90;

    protected final Landschaft land;
    private final double startX;
    private final double startY;
    private final double streckeX;
    private final double streckeY;
    private double gefahren = 0;
    private double wegX = 0;
    private double wegY = 0;

    /** Die Strecken sagen, wie weit die Plattform nach rechts oder nach oben fährt. */
    public Plattform(double x, double y, double streckeX, double streckeY, Landschaft land) {
        super(x, y, 2 * Level.BLOCK, 16);
        this.land = land;
        startX = x;
        startY = y;
        this.streckeX = streckeX;
        this.streckeY = streckeY;
    }

    public void bewege(double zeit) {
        gefahren += TEMPO * zeit;
        double strecke = Math.max(streckeX, streckeY);
        // Erst von 0 bis 1 und dann wieder zurück auf 0
        double teil = gefahren % (2 * strecke) / strecke;
        if (teil > 1) {
            teil = 2 - teil;
        }
        setzePosition(startX + streckeX * teil, startY - streckeY * teil);
    }

    /** Merkt sich auch den Weg, damit die Spielfigur mitfahren kann. */
    protected void setzePosition(double neuX, double neuY) {
        wegX = neuX - x;
        wegY = neuY - y;
        x = neuX;
        y = neuY;
    }

    /** Wird aufgerufen, solange die Spielfigur darauf steht. */
    public void betreten() {
    }

    public double getWegX() {
        return wegX;
    }

    public double getWegY() {
        return wegY;
    }

    @Override
    public void zeichne(GraphicsContext g) {
        Grafik.zeichnePlattform(g, x, y, false, land);
    }
}
