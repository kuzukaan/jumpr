package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Stacheln am Boden. Wer sie berührt, wird getroffen. */
public class Stacheln extends Objekt {

    public Stacheln(double x, double unten) {
        // Etwas schmaler als ein Feld, damit knappe Sprünge gelingen
        super(x + 6, unten - 20, Level.BLOCK - 12, 20);
    }

    @Override
    public void zeichne(GraphicsContext g) {
        Grafik.zeichneStacheln(g, x - 6, y + hoehe);
    }
}
