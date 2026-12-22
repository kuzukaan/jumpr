package jumpr;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.ArcType;

/** Zeichnet alle Figuren und Hintergründe aus einfachen Formen. */
public class Grafik {

    private static final Color DUNKEL = Color.web("#2b2440");
    private static final Color GOLD = Color.web("#ffc83d");

    /** Himmel, Sonne, Wolken und Hügel. Hinten bewegt sich alles langsamer als vorne. */
    public static void zeichneHintergrund(GraphicsContext g, double kameraX) {
        g.setFill(new LinearGradient(0, 0, 0, 1, true, CycleMethod.NO_CYCLE,
                new Stop(0, Color.web("#5aa9e6")), new Stop(1, Color.web("#fdeccb"))));
        g.fillRect(0, 0, Main.BREITE, Main.HOEHE);

        g.setFill(Color.web("#fff6d6"));
        g.fillOval(760, 60, 80, 80);

        for (int i = 0; i < 12; i++) {
            zeichneWolke(g, 80 + i * 330 - kameraX * 0.15, 60 + (i % 3) * 45);
        }
        for (int i = 0; i < 12; i++) {
            zeichneHuegel(g, -120 + i * 340 - kameraX * 0.3, 210, Color.web("#a9d6b8"));
        }
        for (int i = 0; i < 16; i++) {
            zeichneHuegel(g, -260 + i * 380 - kameraX * 0.5, 140, Color.web("#74bb8c"));
        }
    }

    private static void zeichneWolke(GraphicsContext g, double x, double y) {
        g.setFill(Color.web("#ffffff", 0.85));
        g.fillOval(x, y + 14, 60, 30);
        g.fillOval(x + 25, y, 55, 44);
        g.fillOval(x + 60, y + 12, 60, 32);
    }

    private static void zeichneHuegel(GraphicsContext g, double x, double hoehe, Color farbe) {
        g.setFill(farbe);
        g.fillOval(x, Main.HOEHE - 90 - hoehe, 460, hoehe * 2 + 90);
    }

    /** Ein Block aus Erde. Ist darüber frei, wächst oben Gras. */
    public static void zeichneBlock(GraphicsContext g, double x, double y, boolean mitGras) {
        int b = Level.BLOCK;
        g.setFill(Color.web("#a8683f"));
        g.fillRect(x, y, b, b);
        g.setFill(Color.web("#8f5433"));
        g.fillRoundRect(x + 7, y + 22, 12, 7, 5, 5);
        g.fillRoundRect(x + 26, y + 32, 11, 6, 5, 5);
        if (mitGras) {
            g.setFill(Color.web("#4f9d4a"));
            g.fillRect(x, y, b, 13);
            for (int i = 0; i < 3; i++) {
                g.fillOval(x + i * 15, y + 7, 15, 12);
            }
            g.setFill(Color.web("#83cf62"));
            g.fillRect(x, y, b, 6);
        }
    }

    /** Die Spielfigur: ein kleiner Trojaner mit Helm, 30 x 40 Pixel. */
    public static void zeichneSpieler(GraphicsContext g, double x, double y, boolean nachRechts) {
        g.save();
        g.translate(x, y);
        if (!nachRechts) {
            // Spiegeln, damit die Figur nach links schaut
            g.translate(30, 0);
            g.scale(-1, 1);
        }
        // Umhang, Beine, Körper
        g.setFill(Color.web("#c9304a"));
        g.fillPolygon(new double[]{8, 8, -5}, new double[]{20, 34, 35}, 3);
        g.setFill(DUNKEL);
        g.fillRoundRect(6, 32, 8, 8, 3, 3);
        g.fillRoundRect(17, 32, 8, 8, 3, 3);
        g.setFill(Color.web("#3f6fc4"));
        g.fillRoundRect(5, 19, 21, 16, 7, 7);
        g.setFill(GOLD);
        g.fillRect(5, 28, 21, 3);
        // Gesicht, Helm, Helmbusch
        g.setFill(Color.web("#ffd9b0"));
        g.fillRoundRect(6, 6, 21, 16, 8, 8);
        g.setFill(DUNKEL);
        g.fillOval(20, 12, 4, 6);
        g.setFill(GOLD);
        g.fillArc(3, 1, 25, 22, 0, 180, ArcType.ROUND);
        g.fillRoundRect(3, 10, 9, 12, 4, 4);
        g.setFill(Color.web("#e8405a"));
        g.fillRoundRect(4, -3, 19, 6, 6, 6);
        g.fillRoundRect(0, -1, 7, 12, 6, 6);
        g.restore();
    }

    /** Ein Gegner: runder Schleim, 34 x 28 Pixel. */
    public static void zeichneGegner(GraphicsContext g, double x, double y) {
        g.setFill(Color.web("#7a4fc0"));
        g.fillArc(x, y, 34, 50, 0, 180, ArcType.ROUND);
        g.fillRoundRect(x, y + 18, 34, 10, 6, 6);
        g.setFill(Color.web("#a27fe0"));
        g.fillOval(x + 6, y + 4, 9, 6);
        g.setFill(Color.WHITE);
        g.fillOval(x + 6, y + 10, 9, 10);
        g.fillOval(x + 19, y + 10, 9, 10);
        g.setFill(DUNKEL);
        g.fillOval(x + 7, y + 13, 5, 6);
        g.fillOval(x + 20, y + 13, 5, 6);
    }

    /** Eine Münze, 24 x 24 Pixel. */
    public static void zeichneMuenze(GraphicsContext g, double x, double y) {
        g.setFill(Color.web("#d9922b"));
        g.fillOval(x, y, 24, 24);
        g.setFill(GOLD);
        g.fillOval(x + 2, y + 1, 20, 20);
        g.setFill(Color.web("#ffe9a3"));
        g.fillRoundRect(x + 10, y + 6, 4, 10, 4, 4);
    }

    /** Das Zieltor, 80 x 120 Pixel. */
    public static void zeichneZieltor(GraphicsContext g, double x, double y) {
        g.setFill(Color.web("#e9dcc3"));
        g.fillRoundRect(x, y + 16, 80, 104, 8, 8);
        g.fillPolygon(new double[]{x - 8, x + 40, x + 88}, new double[]{y + 22, y - 8, y + 22}, 3);
        g.setFill(Color.web("#cdb994"));
        g.fillRect(x - 4, y + 22, 88, 6);
        g.setFill(DUNKEL);
        g.fillArc(x + 14, y + 38, 52, 60, 0, 180, ArcType.ROUND);
        g.fillRect(x + 14, y + 67, 52, 53);
        g.setFill(GOLD);
        g.fillOval(x + 34, y + 4, 12, 12);
    }
}
