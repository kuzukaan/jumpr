package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Der Sohn vom Schlächter: kleiner und schneller, spuckt aber kein Feuer. */
public class Sohn extends Boss {

    public Sohn(double x, double unten) {
        super(x, unten - 81, 68, 81, 6, 105);
    }

    @Override
    public String getName() {
        return "sohn.name";
    }

    @Override
    public Geschoss schiesse(Spieler spieler) {
        return null;
    }

    @Override
    public void zeichne(GraphicsContext g) {
        if (istSichtbar()) {
            MonsterGrafik.zeichneSohn(g, x, y, schautNachRechts());
        }
    }
}
