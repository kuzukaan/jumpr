package jumpr;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/** Zeichnet die Einzelheiten der Wiese in 1-1 und in den Menüs: Berge, Windmühlen, Büsche und Blumen. */
public class HintergrundWiese {

    private static final Color[] BLUETEN = {
            Color.web("#ff7b8a"), Color.web("#ffd84d"), Color.web("#ffffff"), Color.web("#b58cff")};

    /** Ganz hinten: blasse Berge mit Schnee und Vögel am Himmel. */
    public static void zeichneFerne(GraphicsContext g, double kameraX, double zeit) {
        for (int i = 0; i < 9; i++) {
            double x = -80 + i * 300 - kameraX * 0.2;
            double oben = 190 + i % 3 * 28;
            Grafik.zeichneFlaeche(g, Color.web("#9cc7dc"), x, 480, x + 170, oben, x + 340, 480);
            Grafik.zeichneFlaeche(g, Color.web("#eef7fb"), x + 170, oben, x + 201, oben + 52, x + 184, oben + 42,
                    x + 170, oben + 56, x + 154, oben + 42, x + 139, oben + 52);
        }
        g.setStroke(Color.web("#3d5a78"));
        g.setLineWidth(2);
        for (int i = 0; i < 5; i++) {
            double x = (120 + i * 230 + zeit * 14) % (Main.BREITE + 60) - 30;
            double y = 150 + i % 3 * 26;
            double fluegel = 5 + Math.sin(zeit * 6 + i) * 4;
            g.strokePolyline(new double[] {x - 9, x, x + 9}, new double[] {y - fluegel, y, y - fluegel}, 3);
        }
    }

    /** Die Windmühle steht auf einem hinteren Hügel, y ist ihr Boden. */
    public static void zeichneWindmuehle(GraphicsContext g, double x, double y, double zeit) {
        Grafik.zeichneFlaeche(g, Color.web("#f3e6cf"), x - 17, y, x - 11, y - 66, x + 11, y - 66, x + 17, y);
        Grafik.zeichneFlaeche(g, Color.web("#d9c7a8"), x + 3, y, x + 3, y - 66, x + 11, y - 66, x + 17, y);
        Grafik.zeichneFlaeche(g, Color.web("#c4574a"), x - 15, y - 64, x, y - 86, x + 15, y - 64);
        g.setFill(Color.web("#6b4a35"));
        g.fillRoundRect(x - 5, y - 18, 10, 18, 8, 8);
        // Vier Flügel, die sich langsam drehen
        g.save();
        g.translate(x, y - 66);
        g.rotate(zeit * 25 + 20);
        for (int i = 0; i < 4; i++) {
            g.setFill(Color.web("#fffaf0"));
            g.fillRect(2, -46, 11, 38);
            g.setFill(Color.web("#6b4a35"));
            g.fillRect(-1.5, -48, 3, 48);
            g.rotate(90);
        }
        g.restore();
        g.setFill(Color.web("#6b4a35"));
        g.fillOval(x - 4, y - 70, 8, 8);
    }

    /** Büsche und Blumen am Fuß der vorderen Hügel. */
    public static void zeichneVorne(GraphicsContext g, double kameraX, double boden) {
        double versatz = -kameraX * 0.5;
        for (int i = 0; i < 26; i++) {
            double x = -40 + i * 250 + i % 3 * 35 + versatz;
            g.setFill(Color.web("#4f9560"));
            g.fillOval(x, boden - 26, 46, 40);
            g.fillOval(x + 28, boden - 36, 50, 50);
            g.fillOval(x + 60, boden - 22, 40, 36);
            g.setFill(Color.web("#63ab70"));
            g.fillOval(x + 34, boden - 33, 26, 20);
        }
        for (int i = 0; i < 90; i++) {
            double x = i * 71 + i % 4 * 13 + versatz;
            double y = boden - 12 - i % 5 * 11;
            g.setStroke(Color.web("#4f9560"));
            g.setLineWidth(2);
            g.strokeLine(x, y, x, y + 10);
            g.setFill(BLUETEN[i % BLUETEN.length]);
            g.fillOval(x - 5, y - 4, 6, 6);
            g.fillOval(x - 1, y - 4, 6, 6);
            g.fillOval(x - 3, y - 7, 6, 6);
            g.setFill(Color.web("#f0a63a"));
            g.fillOval(x - 1.5, y - 3.5, 3, 3);
        }
    }
}
