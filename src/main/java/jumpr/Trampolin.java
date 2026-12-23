package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Schleudert die Spielfigur weit nach oben. */
public class Trampolin extends Objekt {

    private final Landschaft land;

    public Trampolin(double x, double unten, Landschaft land) {
        super(x, unten - 20, Level.BLOCK, 20);
        this.land = land;
    }

    @Override
    public void zeichne(GraphicsContext g) {
        Grafik.zeichneTrampolin(g, x, y, land);
    }
}
