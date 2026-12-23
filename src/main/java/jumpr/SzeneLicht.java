package jumpr;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/** Ein Teleport ohne Worte: Das Bild wird hell oder das Licht verschwindet wieder. */
public class SzeneLicht extends Szene {

    private final Color farbe;
    private final boolean abreise;

    public SzeneLicht(Color farbe, boolean abreise) {
        super(0.9);
        this.farbe = farbe;
        this.abreise = abreise;
    }

    @Override
    protected void zeichneBild(GraphicsContext g, double spielerX) {
        double teil = Math.min(1, zeit / dauer);
        double staerke = abreise ? teil : 1 - teil;
        for (int i = 0; i < 6; i++) {
            double radius = (abreise ? teil : 1 + teil) * (90 + i * 60);
            g.setStroke(farbe.deriveColor(0, 1, 1, 0.5 * staerke));
            g.setLineWidth(6);
            g.strokeOval(spielerX + 15 - radius, 420 - radius, radius * 2, radius * 2);
        }
        g.setFill(farbe.deriveColor(0, 1, 1, staerke));
        g.fillRect(0, 0, Main.BREITE, Main.HOEHE);
    }
}
