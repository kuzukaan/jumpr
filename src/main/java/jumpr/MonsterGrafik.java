package jumpr;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.ArcType;

/** Zeichnet die Monster. Alle schauen nach rechts, für links wird gespiegelt. */
public class MonsterGrafik {

    private static final Color DUNKEL = Color.web("#2b2440");

    /** Verschiebt den Nullpunkt an die linke obere Ecke und spiegelt, wenn nötig. */
    private static void beginne(GraphicsContext g, double x, double y, double breite, boolean nachRechts) {
        g.save();
        g.translate(nachRechts ? x : x + breite, y);
        g.scale(nachRechts ? 1 : -1, 1);
    }

    /** Der Golem, 42 x 46 Pixel. Nach dem ersten Treffer hat er Risse. */
    public static void zeichneGolem(GraphicsContext g, double x, double y, boolean nachRechts, boolean kaputt) {
        beginne(g, x, y, 42, nachRechts);
        g.setFill(Color.web("#6f6a72"));
        g.fillRoundRect(7, 34, 12, 12, 4, 4);
        g.fillRoundRect(24, 34, 12, 12, 4, 4);
        g.fillRoundRect(-2, 17, 11, 21, 6, 6);
        g.fillRoundRect(33, 17, 11, 21, 6, 6);
        g.setFill(Color.web("#8f8993"));
        g.fillRoundRect(4, 13, 34, 24, 8, 8);
        g.setFill(Color.web("#a39ca8"));
        g.fillRoundRect(10, 0, 25, 17, 6, 6);
        // Moos auf den Steinen
        g.setFill(Color.web("#6fae58"));
        g.fillRoundRect(10, 0, 14, 4, 4, 4);
        g.fillRoundRect(4, 13, 10, 4, 4, 4);
        g.setFill(Color.web("#ffb12e"));
        g.fillRect(19, 7, 5, 4);
        g.fillRect(28, 7, 5, 4);
        if (kaputt) {
            g.setStroke(DUNKEL);
            g.setLineWidth(1.6);
            g.strokePolyline(new double[] {18, 23, 19, 26}, new double[] {15, 21, 26, 35}, 4);
        }
        g.restore();
    }

    /** Der Zyklop, 36 x 50 Pixel. */
    public static void zeichneZyklop(GraphicsContext g, double x, double y, boolean nachRechts) {
        beginne(g, x, y, 36, nachRechts);
        Color haut = Color.web("#5fa3a0");
        g.setFill(haut.darker());
        g.fillRoundRect(7, 40, 9, 10, 4, 4);
        g.fillRoundRect(20, 40, 9, 10, 4, 4);
        g.setFill(haut);
        g.fillRoundRect(4, 20, 28, 23, 12, 12);
        g.fillRoundRect(0, 23, 7, 17, 6, 6);
        g.fillRoundRect(29, 23, 7, 17, 6, 6);
        g.fillOval(3, 1, 30, 27);
        g.setFill(Color.web("#7a4a24"));
        g.fillRect(5, 36, 26, 7);
        g.setFill(Color.web("#f3e6c4"));
        g.fillPolygon(new double[] {14, 18, 22}, new double[] {4, -6, 4}, 3);
        g.setFill(Color.WHITE);
        g.fillOval(12, 7, 16, 13);
        g.setFill(Color.web("#b3262e"));
        g.fillOval(19, 9, 8, 9);
        g.setFill(DUNKEL);
        g.fillOval(22, 11, 4, 5);
        g.setStroke(DUNKEL);
        g.setLineWidth(2);
        g.strokeLine(11, 6, 28, 8);
        g.strokeLine(15, 24, 26, 24);
        g.restore();
    }

    /** Das fliegende Auge, 38 x 34 Pixel. Die Zeit bewegt die Flügel. */
    public static void zeichneFlugauge(GraphicsContext g, double x, double y, boolean nachRechts, double zeit) {
        beginne(g, x, y, 38, nachRechts);
        double schlag = Math.sin(zeit * 14) * 9;
        g.setFill(Color.web("#5b3a78"));
        g.fillPolygon(new double[] {8, -15, -9, -11, 8}, new double[] {12, 2 - schlag, 12, 20 - schlag / 2, 22}, 5);
        g.fillPolygon(new double[] {30, 53, 47, 49, 30}, new double[] {12, 2 - schlag, 12, 20 - schlag / 2, 22}, 5);
        g.setFill(Color.web("#8553a8"));
        g.fillOval(2, 0, 34, 34);
        g.setFill(Color.WHITE);
        g.fillOval(8, 6, 26, 22);
        g.setFill(Color.web("#e8a21c"));
        g.fillOval(17, 9, 15, 16);
        g.setFill(DUNKEL);
        g.fillOval(23, 11, 5, 12);
        g.setStroke(Color.web("#5b3a78"));
        g.setLineWidth(3);
        g.strokeLine(9, 7, 32, 9);
        g.restore();
    }

    /** Der Endboss, 84 x 100 Pixel. */
    public static void zeichneDaemon(GraphicsContext g, double x, double y, boolean nachRechts,
            boolean wuetend, boolean mundOffen) {
        beginne(g, x, y, 84, nachRechts);
        Color haut = Color.web(wuetend ? "#d3202c" : "#96202f");
        Color horn = Color.web("#efe0bd");

        g.setFill(Color.web("#3a1424"));
        g.fillPolygon(new double[] {24, -24, -12, -20, 20}, new double[] {36, 12, 42, 66, 64}, 5);
        g.fillPolygon(new double[] {60, 108, 96, 104, 64}, new double[] {36, 12, 42, 66, 64}, 5);
        zeichneMachete(g, 6, 62, -38);

        // Beine, Körper und Arme
        g.setFill(haut.darker());
        g.fillRoundRect(18, 74, 19, 26, 8, 8);
        g.fillRoundRect(47, 74, 19, 26, 8, 8);
        g.setFill(haut);
        g.fillRoundRect(14, 34, 56, 48, 22, 22);
        g.fillRoundRect(0, 36, 17, 32, 14, 14);
        g.fillRoundRect(67, 36, 17, 32, 14, 14);
        g.setStroke(haut.darker());
        g.setLineWidth(2);
        g.strokeArc(22, 36, 20, 17, 180, 180, ArcType.OPEN);
        g.strokeArc(43, 36, 20, 17, 180, 180, ArcType.OPEN);
        g.setFill(Color.web("#2a1a1f"));
        g.fillRect(16, 70, 52, 12);
        g.setFill(Color.web("#ffc83d"));
        g.fillOval(36, 70, 12, 12);

        // Kopf mit Hörnern
        g.setFill(horn);
        g.fillPolygon(new double[] {24, 8, 14, 33}, new double[] {14, -12, 18, 22}, 4);
        g.fillPolygon(new double[] {62, 78, 72, 53}, new double[] {14, -12, 18, 22}, 4);
        g.setFill(haut);
        g.fillRoundRect(22, 6, 42, 36, 18, 18);
        g.setFill(Color.web("#ffe14d"));
        g.fillPolygon(new double[] {33, 43, 41}, new double[] {17, 21, 25}, 3);
        g.fillPolygon(new double[] {60, 50, 52}, new double[] {17, 21, 25}, 3);
        g.setFill(mundOffen ? Color.web("#ff8a1f") : Color.web("#2a1a1f"));
        g.fillRoundRect(37, 29, 20, mundOffen ? 11 : 5, 5, 5);
        g.setFill(horn);
        g.fillPolygon(new double[] {39, 41, 43}, new double[] {29, 34, 29}, 3);
        g.fillPolygon(new double[] {51, 53, 55}, new double[] {29, 34, 29}, 3);

        zeichneMachete(g, 77, 62, 38);
        g.restore();
    }

    /** Der Nullpunkt ist der Griff, Winkel 0 zeigt nach oben. */
    private static void zeichneMachete(GraphicsContext g, double x, double y, double winkel) {
        g.save();
        g.translate(x, y);
        g.rotate(winkel);
        g.setFill(Color.web("#4a2d1d"));
        g.fillRoundRect(-3, -4, 6, 16, 3, 3);
        g.setFill(Color.web("#c9d1dc"));
        g.fillPolygon(new double[] {-4, -5, 2, 9, 5}, new double[] {-4, -46, -54, -42, -4}, 5);
        g.setFill(Color.web("#8c95a3"));
        g.fillPolygon(new double[] {-4, -5, -2, -1}, new double[] {-4, -46, -48, -4}, 4);
        g.restore();
    }

    /** Ein Feuerball, 26 x 20 Pixel. */
    public static void zeichneFeuerball(GraphicsContext g, double x, double y, boolean nachRechts) {
        beginne(g, x, y, 26, nachRechts);
        g.setFill(Color.web("#ff5a1f", 0.8));
        g.fillPolygon(new double[] {16, -16, 6, -10, 16}, new double[] {0, 5, 10, 16, 20}, 5);
        g.fillOval(4, 0, 22, 20);
        g.setFill(Color.web("#ffd23d"));
        g.fillOval(11, 4, 13, 12);
        g.restore();
    }
}
