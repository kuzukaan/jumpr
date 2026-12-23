package jumpr;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/** Nach dem Drachen in 3-3: Inarius verwandelt sich in Satan und zeigt sein wahres Gesicht. */
public class SzeneVerrat extends Szene {

    /** Bei diesem Satz verwandelt er sich, dabei spricht niemand. */
    private static final int VERWANDLUNG = 5;

    public SzeneVerrat() {
        super(4.5, "szene.3-3");
    }

    @Override
    protected void zeichneBild(GraphicsContext g, double spielerX) {
        double mitte = spielerX > 560 ? spielerX - 230 : 730;
        double alles = nr * dauer + zeit;
        // Von 0 (noch Engel) bis 1 (ganz Satan)
        double satan = nr < VERWANDLUNG ? 0 : nr > VERWANDLUNG ? 1 : zeit / dauer;
        g.setFill(Color.web("#3a0508", 0.55 * satan));
        g.fillRect(0, 0, Main.BREITE, Main.HOEHE);
        double zittern = satan > 0 && satan < 1 ? Math.sin(zeit * 45) * 5 : 0;
        g.save();
        if (satan < 0.5) {
            double schweben = satan > 0 ? 0 : Math.sin(zeit * 2) * 6;
            EngelGrafik.zeichneInarius(g, mitte + zittern, -260 + kommt() * 660 + satan * 100 + schweben, alles);
        } else {
            g.setGlobalAlpha(geht());
            FinsterGrafik.zeichneSatan(g, mitte + zittern, 450, 1.75, false, alles);
        }
        g.restore();
        if (satan > 0 && satan < 1) {
            // Das Feuer ist in der Mitte der Verwandlung am größten
            double staerke = 1 - Math.abs(satan - 0.5) * 2;
            SzeneFeuer.zeichneSaeule(g, mitte, 60 + 110 * staerke, 200 + 300 * staerke, zeit);
            g.setFill(Color.web("#fff0d0", Math.max(0, staerke * 1.6 - 0.8)));
            g.fillRect(0, 0, Main.BREITE, Main.HOEHE);
        } else if (geht() < 1) {
            SzeneFeuer.zeichneSaeule(g, mitte, 150 * (1 - geht()), 380, zeit);
        }
    }
}
