package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Eine Waffe, die im Bosskampf von oben fällt: in einer Kiste oder ohne Kiste. */
public class Kiste extends Figur {

    private final Waffe waffe;

    public Kiste(double x, Waffe waffe) {
        super(x, 0, 42, hoeheVon(waffe));
        this.waffe = waffe;
        if (waffe.istSchwert() && waffe != Waffe.SCHWERTER) {
            // Große Schwerter beginnen über dem Bild
            y = -hoehe - 30;
        }
    }

    private static double hoeheVon(Waffe waffe) {
        return switch (waffe) {
            case GOETTERSCHWERT -> 160;
            case SAMURAISCHWERT -> 120;
            default -> 42;
        };
    }

    public void bewege(Level level, double zeit) {
        falle(level, zeit);
    }

    public Waffe getWaffe() {
        return waffe;
    }

    @Override
    public void zeichne(GraphicsContext g) {
        double mitte = x + breite / 2;
        switch (waffe) {
            case GOETTERSCHWERT -> FigurenGrafik.zeichneFallendesSchwert(g, mitte, y + hoehe);
            case SAMURAISCHWERT -> FigurenGrafik.zeichneFallendesSamuraischwert(g, mitte, y + hoehe);
            case REVOLVER -> FigurenGrafik.zeichneFallendenRevolver(g, mitte, y + hoehe);
            default -> FigurenGrafik.zeichneKiste(g, x, y, waffe);
        }
    }
}
