package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Ein Monster aus Stein: langsam, braucht aber zwei Treffer. */
public class Golem extends Gegner {

    public Golem(double x, double unten) {
        super(x, unten - 46, 42, 46, 50, 2);
    }

    @Override
    public void zeichne(GraphicsContext g) {
        if (istSichtbar()) {
            MonsterGrafik.zeichneGolem(g, x, y, tempoX > 0, leben == 1);
        }
    }
}
