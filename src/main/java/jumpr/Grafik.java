package jumpr;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.shape.StrokeLineJoin;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

/** Zeichnet Blöcke, Gegenstände und Anzeigen aus einfachen Formen. */
public class Grafik {

    private static final Color DUNKEL = Color.web("#2b2440");
    private static final Color GOLD = Color.web("#ffc83d");

    /** Eine Fläche mit geraden Kanten: abwechselnd x und y jeder Ecke. */
    static void zeichneFlaeche(GraphicsContext g, Color farbe, double... ecken) {
        g.setFill(farbe);
        g.beginPath();
        g.moveTo(ecken[0], ecken[1]);
        for (int i = 2; i < ecken.length; i += 2) {
            g.lineTo(ecken[i], ecken[i + 1]);
        }
        g.closePath();
        g.fill();
    }

    /** Ein Strich mit runden Enden durch alle Punkte: abwechselnd x und y. */
    static void zeichneLinie(GraphicsContext g, Color farbe, double dicke, double... punkte) {
        g.save();
        g.setStroke(farbe);
        g.setLineWidth(dicke);
        g.setLineCap(StrokeLineCap.ROUND);
        g.setLineJoin(StrokeLineJoin.ROUND);
        g.beginPath();
        g.moveTo(punkte[0], punkte[1]);
        for (int i = 2; i < punkte.length; i += 2) {
            g.lineTo(punkte[i], punkte[i + 1]);
        }
        g.stroke();
        g.restore();
    }

    /** Verschiebt den Nullpunkt an die linke obere Ecke und spiegelt, wenn nötig. Danach braucht es restore(). */
    static void beginne(GraphicsContext g, double x, double y, double breite, boolean nachRechts) {
        g.save();
        g.translate(nachRechts ? x : x + breite, y);
        g.scale(nachRechts ? 1 : -1, 1);
    }

    /** Ein Block aus Erde. Ist darüber frei, wächst oben Gras. In der Arena ist es ein glühendes Gitter. */
    public static void zeichneBlock(GraphicsContext g, double x, double y, boolean mitGras, Landschaft land) {
        if (land.welt > 1) {
            FallenGrafik.zeichneBlock(g, x, y, mitGras, land);
            return;
        }
        int b = Level.BLOCK;
        g.setFill(land.erde);
        g.fillRect(x, y, b, b);
        g.setFill(land.erdeDunkel);
        if (land == Landschaft.ARENA) {
            for (int i = 0; i < 9; i++) {
                g.fillRoundRect(x + 4 + i % 3 * 14, y + 13 + i / 3 * 11, 9, 7, 3, 3);
            }
        } else {
            g.fillRoundRect(x + 7, y + 22, 12, 7, 5, 5);
            g.fillRoundRect(x + 26, y + 32, 11, 6, 5, 5);
        }
        if (mitGras) {
            g.setFill(land.gras);
            g.fillRect(x, y, b, land == Landschaft.ARENA ? 10 : 13);
            for (int i = 0; i < 3 && land != Landschaft.ARENA; i++) {
                g.fillOval(x + i * 15, y + 7, 15, 12);
            }
            g.setFill(land.grasHell);
            g.fillRect(x, y, b, land == Landschaft.ARENA ? 3 : 6);
        }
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

    /** Eine Plattform, 90 x 16 Pixel. Morsche Plattformen sind rot und haben Risse. */
    public static void zeichnePlattform(GraphicsContext g, double x, double y, boolean morsch, Landschaft land) {
        if (land.welt > 1) {
            FallenGrafik.zeichnePlattform(g, x, y, morsch, land);
            return;
        }
        g.setFill(Color.web(morsch ? "#8c3a34" : "#8a5a34"));
        g.fillRoundRect(x, y, 90, 16, 8, 8);
        g.setFill(Color.web(morsch ? "#d9776a" : "#c98d55"));
        g.fillRoundRect(x, y, 90, 9, 8, 8);
        if (morsch) {
            g.setStroke(DUNKEL);
            g.setLineWidth(1.5);
            for (int i = 0; i < 3; i++) {
                g.strokeLine(x + 20 + i * 25, y, x + 15 + i * 25, y + 15);
            }
        }
    }

    /** Ein Ziegel, den eine große Figur zerstören kann. */
    public static void zeichneZiegel(GraphicsContext g, double x, double y, Landschaft land) {
        if (land.welt > 1) {
            FallenGrafik.zeichneZiegel(g, x, y, land);
            return;
        }
        g.setFill(Color.web("#e0b48c"));
        g.fillRect(x, y, 45, 45);
        g.setFill(Color.web("#c0583c"));
        for (int reihe = 0; reihe < 3; reihe++) {
            int breit = reihe % 2 == 0 ? 27 : 12;
            g.fillRect(x + 1, y + 1 + reihe * 15, breit, 13);
            g.fillRect(x + breit + 3, y + 1 + reihe * 15, 41 - breit, 13);
        }
    }

    /** Drei Spitzen, y ist der Boden. */
    public static void zeichneStacheln(GraphicsContext g, double x, double y, Landschaft land) {
        if (land.welt > 1) {
            FallenGrafik.zeichneStacheln(g, x, y, land);
            return;
        }
        for (int i = 0; i < 3; i++) {
            double links = x + i * 15;
            g.setFill(Color.web("#8c95a3"));
            g.fillPolygon(new double[] {links, links + 7.5, links + 15}, new double[] {y, y - 26, y}, 3);
            g.setFill(Color.web("#dfe5ee"));
            g.fillPolygon(new double[] {links + 2, links + 7.5, links + 7.5}, new double[] {y, y - 26, y}, 3);
        }
    }

    public static void zeichneTrampolin(GraphicsContext g, double x, double y, Landschaft land) {
        if (land.welt > 1) {
            FallenGrafik.zeichneTrampolin(g, x, y, land);
            return;
        }
        g.setStroke(Color.web("#8c95a3"));
        g.setLineWidth(3);
        g.strokePolyline(new double[] {x + 10, x + 35, x + 10, x + 35},
                new double[] {y + 18, y + 14, y + 10, y + 6}, 4);
        g.setFill(DUNKEL);
        g.fillRoundRect(x + 3, y + 16, 39, 4, 3, 3);
        g.setFill(Color.web("#e8405a"));
        g.fillRoundRect(x, y, 45, 7, 6, 6);
    }

    /** Eine Dose mit Flügeln, 28 x 32 Pixel. */
    public static void zeichneEnergydrink(GraphicsContext g, double x, double y) {
        g.setFill(Color.WHITE);
        g.fillPolygon(new double[] {x + 7, x - 7, x + 7}, new double[] {y + 10, y + 3, y + 20}, 3);
        g.fillPolygon(new double[] {x + 21, x + 35, x + 21}, new double[] {y + 10, y + 3, y + 20}, 3);
        g.setFill(Color.web("#1f3f94"));
        g.fillRoundRect(x + 5, y, 18, 32, 6, 6);
        g.setFill(Color.web("#d5dce6"));
        g.fillPolygon(new double[] {x + 5, x + 23, x + 23, x + 5}, new double[] {y + 19, y + 9, y + 20, y + 29}, 4);
        g.fillRoundRect(x + 6, y, 16, 3, 3, 3);
        g.setFill(GOLD);
        g.fillOval(x + 8, y + 12, 12, 12);
        g.setFill(Color.web("#d3202c"));
        g.fillPolygon(new double[] {x + 15, x + 10, x + 14, x + 13, x + 18, x + 14},
                new double[] {y + 11, y + 19, y + 18, y + 25, y + 16, y + 17}, 6);
    }

    public static void zeichneStern(GraphicsContext g, double x, double y) {
        double[] eckenX = new double[10];
        double[] eckenY = new double[10];
        for (int i = 0; i < 10; i++) {
            // Außen und innen liegende Ecken wechseln sich ab
            double radius = i % 2 == 0 ? 17 : 8;
            double winkel = Math.toRadians(i * 36 - 90);
            eckenX[i] = x + 14 + Math.cos(winkel) * radius;
            eckenY[i] = y + 17 + Math.sin(winkel) * radius;
        }
        g.setFill(GOLD);
        g.fillPolygon(eckenX, eckenY, 10);
        g.setStroke(Color.web("#d9922b"));
        g.setLineWidth(2);
        g.strokePolygon(eckenX, eckenY, 10);
        g.setFill(DUNKEL);
        g.fillOval(x + 9, y + 14, 3, 6);
        g.fillOval(x + 16, y + 14, 3, 6);
    }

    /** Der Lebensbalken vom Boss. "anteil" geht von 0 bis 1. */
    public static void zeichneBossLeben(GraphicsContext g, String name, double anteil) {
        g.setFill(Color.web("#2b2440", 0.75));
        g.fillRoundRect(280, 70, 400, 40, 16, 16);
        g.setFill(Color.WHITE);
        g.setFont(Font.font("SansSerif", FontWeight.BOLD, 13));
        g.fillText(name, 296, 86);
        g.setFill(Color.web("#5a5170"));
        g.fillRoundRect(296, 92, 368, 10, 8, 8);
        g.setFill(Color.web("#e8405a"));
        g.fillRoundRect(296, 92, 368 * anteil, 10, 8, 8);
    }

    /** Was jemand in einer Szene sagt, mit seinem Namen darüber. Spricht die Figur, zeigt die Blase nach links. */
    public static void zeichneSprechblase(GraphicsContext g, String name, String text, boolean links) {
        if (links) {
            zeichneFlaeche(g, Color.WHITE, 160, 190, 200, 190, 130, 225);
        } else {
            zeichneFlaeche(g, Color.WHITE, 540, 190, 580, 190, 610, 225);
        }
        g.setFill(Color.WHITE);
        g.fillRoundRect(110, 105, 520, 92, 24, 24);
        g.setFill(Color.web(links ? "#2f6fb3" : "#c9304a"));
        g.setFont(Font.font("SansSerif", FontWeight.BOLD, 15));
        g.fillText(name, 134, 134);
        g.setFill(DUNKEL);
        g.setFont(Font.font("SansSerif", FontWeight.BOLD, 18));
        // Steht im Text ein Zeilenumbruch, sind es zwei Zeilen
        g.fillText(text, 134, text.contains("\n") ? 157 : 166, 474);
    }

    /** Ein kurzer Hinweis unten im Bild. */
    public static void zeichneHinweis(GraphicsContext g, String text) {
        g.setFill(Color.web("#2b2440", 0.75));
        g.fillRoundRect(250, 494, 460, 32, 16, 16);
        g.setFill(Color.WHITE);
        g.setFont(Font.font("SansSerif", FontWeight.BOLD, 14));
        g.setTextAlign(TextAlignment.CENTER);
        g.fillText(text, 480, 515);
        g.setTextAlign(TextAlignment.LEFT);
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
}
