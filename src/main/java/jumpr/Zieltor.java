package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Das Ziel. Im Bosslevel bleibt es zu, bis der Boss besiegt ist. */
public class Zieltor extends Objekt {

    private boolean offen = true;

    public Zieltor(double x, double y) {
        super(x, y, 80, 120);
    }

    public void setOffen(boolean offen) {
        this.offen = offen;
    }

    public boolean istOffen() {
        return offen;
    }

    @Override
    public void zeichne(GraphicsContext g) {
        Grafik.zeichneZieltor(g, x, y, offen);
    }
}
