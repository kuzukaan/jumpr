package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Ein schwarzer Engel mit weißen Augen. Er wirft Schatten auf die Figur. */
public class SchwarzerEngel extends Flieger {

    public SchwarzerEngel(double x, double y) {
        super(x, y, 40, 56, 80, 110, 24);
    }

    @Override
    public Geschoss schiesse(Spieler spieler) {
        return wirf(spieler, Geschoss.Art.SCHATTEN);
    }

    @Override
    public void zeichne(GraphicsContext g) {
        FinsterGrafik.zeichneEngel(g, x, y, tempoX > 0, flugzeit);
    }
}
