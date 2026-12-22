package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Der Schild aus dem Bonusblock. Er rutscht davon und macht die Figur stark. */
public class Extra extends Figur {

    private double tempoX = 80;

    public Extra(double x, double y) {
        super(x, y, 28, 28);
    }

    public void bewege(Level level, double zeit) {
        falle(level, zeit);
        if (bewegeX(tempoX * zeit, level)) {
            tempoX = -tempoX;
        }
    }

    @Override
    public void zeichne(GraphicsContext g) {
        Grafik.zeichneSchild(g, x, y);
    }
}
