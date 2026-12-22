package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Ein Riese mit einem Auge: schneller als der Golem, aber nur ein Treffer. */
public class Zyklop extends Gegner {

    public Zyklop(double x, double unten) {
        super(x, unten - 50, 36, 50, 95, 1);
    }

    @Override
    public void zeichne(GraphicsContext g) {
        MonsterGrafik.zeichneZyklop(g, x, y, tempoX > 0);
    }
}
