package jumpr;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/** In 2-2 wird der Wolf Gundi gezähmt. In 2-3 nimmt er Abschied, weil sein Bruder tot ist. */
public class SzeneGundi extends Szene {

    /** Ab diesem Satz ist Gundi zahm. */
    private static final int ZAHM = 3;

    private final boolean zaehmen;

    public SzeneGundi(boolean zaehmen) {
        super(4.5, zaehmen ? "szene.2-2" : "szene.2-3");
        this.zaehmen = zaehmen;
    }

    @Override
    protected void zeichneBild(GraphicsContext g, double spielerX) {
        // Er bleibt auf der Seite, auf der mehr Platz ist
        double seite = spielerX < 560 ? 1 : -1;
        if (zaehmen) {
            // Er schleicht heran, springt wütend vor und wird dann ruhig
            double abstand = 520 - kommt() * 330 - (nr >= 1 ? 40 : 0) - (nr >= ZAHM ? 50 : 0);
            double zittern = nr < ZAHM ? Math.sin(zeit * 30) * 2 : 0;
            double schritt = nr == 0 && zeit < 0.7 ? Math.sin(zeit * 20) : 0;
            double x = spielerX + 15 + seite * abstand + zittern;
            WuestenGrafik.zeichneGundi(g, x, 450, seite < 0, schritt, nr < ZAHM);
            if (nr >= ZAHM) {
                zeichneHerz(g, x - seite * 30, 366 - Math.sin(zeit * 3) * 6);
            }
            return;
        }
        // Der tote Bruder löst sich in Rauch auf
        double rauch = Math.max(0, 1 - (nr * dauer + zeit) / (2 * dauer));
        g.save();
        g.setGlobalAlpha(rauch);
        g.translate(spielerX + 15 + seite * 270, 422);
        g.rotate(seite * 82);
        WuestenGrafik.zeichneWolfsmann(g, -31, -96, seite < 0, 0, true);
        g.restore();
        // Mit dem letzten Satz dreht sich Gundi um und läuft davon
        double weg = istLetzterSatz() ? Math.max(0, zeit - 1.8) * 420 : 0;
        double x = spielerX + 15 + seite * (90 + weg);
        WuestenGrafik.zeichneGundi(g, x, 450, weg > 0 == seite > 0, weg > 0 ? Math.sin(zeit * 18) : 0, false);
    }

    private void zeichneHerz(GraphicsContext g, double x, double y) {
        g.setFill(Color.web("#ff4a6a"));
        g.fillOval(x - 12, y - 8, 13, 13);
        g.fillOval(x - 1, y - 8, 13, 13);
        Grafik.zeichneFlaeche(g, Color.web("#ff4a6a"), x - 11, y + 1, x + 11, y + 1, x, y + 15);
    }
}
