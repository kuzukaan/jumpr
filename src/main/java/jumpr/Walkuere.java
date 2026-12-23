package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Eine schwarz gekleidete Walküre. Sie ist das schnellste Monster im Spiel. */
public class Walkuere extends Flieger {

    public Walkuere(double x, double unten) {
        super(x, unten - 92, 48, 54, 270, 230, 34);
    }

    @Override
    public void zeichne(GraphicsContext g) {
        FinsterGrafik.zeichneWalkuere(g, x, y, tempoX > 0, flugzeit);
    }
}
