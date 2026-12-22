package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Ein brennender Hund mit Flügeln. Er ist das schnellste Monster und fliegt dicht über dem Boden. */
public class Hoellenhund extends Flieger {

    public Hoellenhund(double x, double unten) {
        super(x, unten - 88, 58, 38, 170, 180, 45);
    }

    @Override
    public void zeichne(GraphicsContext g) {
        MonsterGrafik.zeichneHoellenhund(g, x, y, tempoX > 0, flugzeit);
    }
}
