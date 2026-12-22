package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Schleudert die Spielfigur weit nach oben. */
public class Trampolin extends Objekt {

    public Trampolin(double x, double unten) {
        super(x, unten - 20, Level.BLOCK, 20);
    }

    @Override
    public void zeichne(GraphicsContext g) {
        Grafik.zeichneTrampolin(g, x, y);
    }
}
