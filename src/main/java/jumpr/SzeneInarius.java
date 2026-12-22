package jumpr;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/** Nach dem Sieg über den Schlächter schwebt der Engel Inarius herab und öffnet das Tor. */
public class SzeneInarius extends Szene {

    public SzeneInarius() {
        super(4, "inarius.name", "szene.ende.a", "szene.ende.b");
    }

    @Override
    protected void zeichneFigur(GraphicsContext g, double spielerX) {
        double da = Math.min(kommt(), geht());
        // Ein Lichtstrahl von oben
        Grafik.zeichneFlaeche(g, Color.web("#fff3c4", 0.35 * da), 690, 0, 770, 0, 860, 450, 600, 450);
        EngelGrafik.zeichneInarius(g, 730, -260 + da * 660 + Math.sin(zeit * 2) * 6, nr * dauer + zeit);
    }
}
