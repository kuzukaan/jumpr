package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Ein großes Monster aus lila Stein: langsam, braucht aber zwei Treffer. */
public class Golem extends Gegner {

    public Golem(double x, double unten) {
        super(x, unten - 64, 58, 64, 50, 2);
    }

    @Override
    public void zeichne(GraphicsContext g) {
        if (istSichtbar()) {
            MonsterGrafik.zeichneGolem(g, x, y, tempoX > 0, leben == 1);
        }
    }
}
