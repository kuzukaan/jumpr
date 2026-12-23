package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Eine Waffe, die im Bosskampf von oben fällt: in einer Kiste oder als Götterschwert ohne Kiste. */
public class Kiste extends Figur {

    private final Waffe waffe;

    public Kiste(double x, Waffe waffe) {
        // Das Götterschwert ist viel größer als eine Kiste und beginnt über dem Bild
        super(x, waffe == Waffe.GOETTERSCHWERT ? -190 : 0, 42, waffe == Waffe.GOETTERSCHWERT ? 160 : 42);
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
        if (waffe == Waffe.GOETTERSCHWERT) {
            FigurenGrafik.zeichneFallendesSchwert(g, x + breite / 2, y + hoehe);
        } else {
            FigurenGrafik.zeichneKiste(g, x, y, waffe);
        }
    }
}
