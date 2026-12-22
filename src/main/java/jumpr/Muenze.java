package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Eine Münze zum Einsammeln. */
public class Muenze extends Objekt {

    public Muenze(double x, double y) {
        super(x, y, 24, 24);
    }

    @Override
    public void zeichne(GraphicsContext g) {
        Grafik.zeichneMuenze(g, x, y);
    }
}
