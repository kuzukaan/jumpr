package jumpr;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.ArcType;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/** Zeichnet alle Figuren und Hintergründe aus einfachen Formen. */
public class Grafik {

    private static final Color DUNKEL = Color.web("#2b2440");
    private static final Color GOLD = Color.web("#ffc83d");

    /** Die drei Spielfiguren unterscheiden sich in der Farbe von Kleidung und Umhang. */
    private static final Color[] KLEIDUNG =
            {Color.web("#3f6fc4"), Color.web("#3c9d6b"), Color.web("#7b56c9")};
    private static final Color[] UMHANG =
            {Color.web("#e8405a"), Color.web("#ff8c42"), Color.web("#35b6c9")};
    public static final int FIGUREN = KLEIDUNG.length;

    /** Die Landschaft als Hintergrund für alle Menüs. */
    public static Canvas erstelleHintergrund() {
        Canvas canvas = new Canvas(Main.BREITE, Main.HOEHE);
        GraphicsContext g = canvas.getGraphicsContext2D();
        zeichneHintergrund(g, 0);
        for (int x = 0; x < Main.BREITE; x += Level.BLOCK) {
            zeichneBlock(g, x, Main.HOEHE - Level.BLOCK, true);
        }
        return canvas;
    }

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
    public static void zeichneSpieler(GraphicsContext g, double x, double y,
                                      boolean nachRechts, int figur, boolean stark) {
        g.save();
        g.translate(x, y);
        if (!nachRechts) {
            // Spiegeln, damit die Figur nach links schaut
            g.translate(30, 0);
            g.scale(-1, 1);
        }
        // Umhang, Beine, Körper
        g.setFill(UMHANG[figur].darker());
        g.fillPolygon(new double[]{8, 8, -5}, new double[]{20, 34, 35}, 3);
        g.setFill(DUNKEL);
        g.fillRoundRect(6, 32, 8, 8, 3, 3);
        g.fillRoundRect(17, 32, 8, 8, 3, 3);
        g.setFill(KLEIDUNG[figur]);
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
        g.setFill(UMHANG[figur]);
        g.fillRoundRect(4, -3, 19, 6, 6, 6);
        g.fillRoundRect(0, -1, 7, 12, 6, 6);
        if (stark) {
            zeichneSchild(g, 14, 16);
        }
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

    /** Das Zieltor, 80 x 120 Pixel. Ist es zu, sieht man ein Gitter. */
    public static void zeichneZieltor(GraphicsContext g, double x, double y, boolean offen) {
        g.setFill(Color.web("#e9dcc3"));
        g.fillRoundRect(x, y + 16, 80, 104, 8, 8);
        g.fillPolygon(new double[]{x - 8, x + 40, x + 88}, new double[]{y + 22, y - 8, y + 22}, 3);
        g.setFill(Color.web("#cdb994"));
        g.fillRect(x - 4, y + 22, 88, 6);
        g.setFill(DUNKEL);
        g.fillArc(x + 14, y + 38, 52, 60, 0, 180, ArcType.ROUND);
        g.fillRect(x + 14, y + 67, 52, 53);
        if (!offen) {
            g.setFill(Color.web("#8d86a8"));
            for (int i = 0; i < 4; i++) {
                g.fillRect(x + 18 + i * 13, y + 48, 4, 72);
            }
            g.fillRect(x + 14, y + 80, 52, 4);
        }
        g.setFill(GOLD);
        g.fillOval(x + 34, y + 4, 12, 12);
    }

    /** Der Boss, 84 x 70 Pixel. Die Punkte über ihm sind seine Leben. */
    public static void zeichneBoss(GraphicsContext g, double x, double y, int leben) {
        g.setFill(Color.web("#a82f4e"));
        g.fillArc(x, y, 84, 125, 0, 180, ArcType.ROUND);
        g.fillRoundRect(x, y + 50, 84, 20, 12, 12);
        // Hörner
        g.setFill(Color.web("#fdeccb"));
        g.fillPolygon(new double[]{x + 8, x + 24, x + 6}, new double[]{y + 20, y + 6, y - 10}, 3);
        g.fillPolygon(new double[]{x + 76, x + 60, x + 78}, new double[]{y + 20, y + 6, y - 10}, 3);
        // Augen und Mund
        g.setFill(Color.WHITE);
        g.fillOval(x + 18, y + 20, 20, 22);
        g.fillOval(x + 46, y + 20, 20, 22);
        g.setFill(DUNKEL);
        g.fillOval(x + 25, y + 28, 9, 11);
        g.fillOval(x + 50, y + 28, 9, 11);
        g.fillRoundRect(x + 26, y + 50, 32, 8, 8, 8);
        g.setFill(GOLD);
        for (int i = 0; i < leben; i++) {
            g.fillOval(x + 18 + i * 18, y - 28, 12, 12);
        }
    }

    /** Der Bonusblock: voll mit Stern, leer nur grau. */
    public static void zeichneBonusblock(GraphicsContext g, double x, double y, boolean voll) {
        int b = Level.BLOCK;
        g.setFill(voll ? Color.web("#d9922b") : Color.web("#7d7690"));
        g.fillRoundRect(x, y, b, b, 10, 10);
        g.setFill(voll ? GOLD : Color.web("#9a93ad"));
        g.fillRoundRect(x + 4, y + 4, b - 8, b - 8, 8, 8);
        if (voll) {
            g.setFill(Color.WHITE);
            g.setFont(Font.font("SansSerif", FontWeight.BOLD, 26));
            g.fillText("+", x + 12, y + 32);
        }
    }

    /** Der Schild aus dem Bonusblock, 28 x 28 Pixel. */
    public static void zeichneSchild(GraphicsContext g, double x, double y) {
        g.setFill(Color.web("#b06f1f"));
        g.fillOval(x, y, 28, 28);
        g.setFill(GOLD);
        g.fillOval(x + 3, y + 3, 22, 22);
        g.setFill(Color.web("#e8405a"));
        g.fillOval(x + 9, y + 9, 10, 10);
    }

    /** Eine bewegte Plattform, 90 x 16 Pixel. */
    public static void zeichnePlattform(GraphicsContext g, double x, double y) {
        g.setFill(Color.web("#8a5a34"));
        g.fillRoundRect(x, y, 90, 16, 8, 8);
        g.setFill(Color.web("#c98d55"));
        g.fillRoundRect(x, y, 90, 9, 8, 8);
    }

    /** Die Leiste oben im Level: abwechselnd Beschriftung und Wert. */
    public static void zeichneAnzeige(GraphicsContext g, String[] titel, String[] werte) {
        g.setFill(Color.web("#2b2440", 0.75));
        g.fillRoundRect(16, 12, 860, 50, 24, 24);
        for (int i = 0; i < titel.length; i++) {
            double x = 45 + i * 172;
            g.setFill(Color.web("#cfc8e6"));
            g.setFont(Font.font("SansSerif", FontWeight.NORMAL, 11));
            g.fillText(titel[i], x, 30);
            g.setFill(Color.WHITE);
            g.setFont(Font.font("SansSerif", FontWeight.BOLD, 19));
            g.fillText(werte[i], x, 52);
        }
    }

    /** Eine Figur in der Auswahl für ein neues Spiel, doppelt so groß. */
    public static void zeichneAuswahl(GraphicsContext g, double x, double y, int figur, boolean gewaehlt) {
        g.setFill(gewaehlt ? Color.web("#ffe9a3") : Color.web("#e6e3ee"));
        g.fillRoundRect(x, y, 84, 86, 14, 14);
        g.save();
        g.translate(x + 14, y + 6);
        g.scale(1.8, 1.8);
        zeichneSpieler(g, 0, 3, true, figur, false);
        g.restore();
    }
}
