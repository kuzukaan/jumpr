package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Eine Kiste mit einer Waffe. Sie fällt von oben ins Bosslevel. */
public class Kiste extends Figur {

    private final Waffe waffe;

    public Kiste(double x, Waffe waffe) {
        super(x, 0, 42, 42);
        this.waffe = waffe;
    }

    public void bewege(Level level, double zeit) {
        falle(level, zeit);
    }

    public Waffe getWaffe() {
        return waffe;
    }

    @Override
    public void zeichne(GraphicsContext g) {
        FigurenGrafik.zeichneKiste(g, x, y, waffe);
    }
}
