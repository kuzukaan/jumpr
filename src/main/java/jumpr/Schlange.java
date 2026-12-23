package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Eine Schlange mit Flügeln, sie schlängelt sich über der Wüste durch die Luft. */
public class Schlange extends Flieger {

    public Schlange(double x, double y) {
        super(x, y, 66, 28, 110, 150, 28);
    }

    @Override
    public void zeichne(GraphicsContext g) {
        WuestenGrafik.zeichneSchlange(g, x, y, tempoX > 0, flugzeit);
    }
}
