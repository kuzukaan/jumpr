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
import javafx.scene.text.TextAlignment;

/** Zeichnet alle Figuren und Hintergründe aus einfachen Formen. */
public class Grafik {

    private static final Color DUNKEL = Color.web("#2b2440");
    private static final Color GOLD = Color.web("#ffc83d");


    /** Die Landschaft als Hintergrund für alle Menüs. */
    public static Canvas erstelleHintergrund() {
        Canvas canvas = new Canvas(Main.BREITE, Main.HOEHE);
        GraphicsContext g = canvas.getGraphicsContext2D();
        zeichneHintergrund(g, 0, false);
        for (int x = 0; x < Main.BREITE; x += Level.BLOCK) {
            zeichneBlock(g, x, Main.HOEHE - Level.BLOCK, true, false);
        }
        return canvas;
    }

    /** Himmel, Wolken und Hügel. Hinten bewegt sich alles langsamer als vorne. */
    public static void zeichneHintergrund(GraphicsContext g, double kameraX, boolean duester) {
        String oben = duester ? "#1a1030" : "#5aa9e6";
        String unten = duester ? "#8c2f39" : "#fdeccb";
        g.setFill(new LinearGradient(0, 0, 0, 1, true, CycleMethod.NO_CYCLE,
                new Stop(0, Color.web(oben)), new Stop(1, Color.web(unten))));
        g.fillRect(0, 0, Main.BREITE, Main.HOEHE);

        // Sonne oder roter Mond
        g.setFill(Color.web(duester ? "#e2574c" : "#fff6d6"));
        g.fillOval(760, 60, 80, 80);

        g.setFill(Color.web(duester ? "#3a2348" : "#ffffff", 0.85));
        for (int i = 0; i < 14; i++) {
            zeichneWolke(g, 80 + i * 330 - kameraX * 0.15, 60 + (i % 3) * 45);
        }
        for (int i = 0; i < 14; i++) {
            zeichneHuegel(g, -120 + i * 340 - kameraX * 0.3, 210, Color.web(duester ? "#40233f" : "#a9d6b8"));
        }
        for (int i = 0; i < 18; i++) {
            zeichneHuegel(g, -260 + i * 380 - kameraX * 0.5, 140, Color.web(duester ? "#2a1730" : "#74bb8c"));
        }
    }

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

    private static void zeichneWolke(GraphicsContext g, double x, double y) {
        g.fillOval(x, y + 14, 60, 30);
        g.fillOval(x + 25, y, 55, 44);
        g.fillOval(x + 60, y + 12, 60, 32);
    }

    private static void zeichneHuegel(GraphicsContext g, double x, double hoehe, Color farbe) {
        g.setFill(farbe);
        g.fillOval(x, Main.HOEHE - 90 - hoehe, 460, hoehe * 2 + 90);
    }

    /** Ein Block aus Erde. Ist darüber frei, wächst oben Gras. */
    public static void zeichneBlock(GraphicsContext g, double x, double y, boolean mitGras, boolean duester) {
        int b = Level.BLOCK;
        g.setFill(Color.web(duester ? "#4a3a4f" : "#a8683f"));
        g.fillRect(x, y, b, b);
        g.setFill(Color.web(duester ? "#392b3f" : "#8f5433"));
        g.fillRoundRect(x + 7, y + 22, 12, 7, 5, 5);
        g.fillRoundRect(x + 26, y + 32, 11, 6, 5, 5);
        if (mitGras) {
            g.setFill(Color.web(duester ? "#7a2f3a" : "#4f9d4a"));
            g.fillRect(x, y, b, 13);
            for (int i = 0; i < 3; i++) {
                g.fillOval(x + i * 15, y + 7, 15, 12);
            }
            g.setFill(Color.web(duester ? "#b5483f" : "#83cf62"));
            g.fillRect(x, y, b, 6);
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
    public static void zeichnePlattform(GraphicsContext g, double x, double y, boolean morsch) {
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
    public static void zeichneZiegel(GraphicsContext g, double x, double y) {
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
    public static void zeichneStacheln(GraphicsContext g, double x, double y) {
        for (int i = 0; i < 3; i++) {
            double links = x + i * 15;
            g.setFill(Color.web("#8c95a3"));
            g.fillPolygon(new double[] {links, links + 7.5, links + 15}, new double[] {y, y - 26, y}, 3);
            g.setFill(Color.web("#dfe5ee"));
            g.fillPolygon(new double[] {links + 2, links + 7.5, links + 7.5}, new double[] {y, y - 26, y}, 3);
        }
    }

    public static void zeichneTrampolin(GraphicsContext g, double x, double y) {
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
