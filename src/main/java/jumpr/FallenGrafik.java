package jumpr;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.ArcType;

/** Blöcke, Plattformen und Fallen von Welt 2 (altes Ägypten) und Welt 3 (verfaulter Weltenbaum). */
public class FallenGrafik {

    private static final Color GOLD = Color.web("#f2c14e");
    private static final Color TUERKIS = Color.web("#2bb3a3");
    private static final Color DUNKEL = Color.web("#1a1218");

    /** Welt 2: Sandstein mit Hieroglyphen. Welt 3: Erde mit Wurzeln, oben Moos. */
    public static void zeichneBlock(GraphicsContext g, double x, double y, boolean oben, Landschaft land) {
        int b = Level.BLOCK;
        int nr = (int) Math.abs(x / b * 7 + y / b * 3) % 5;
        g.setFill(land.erde);
        g.fillRect(x, y, b, b);
        if (land.welt == 2) {
            g.setFill(land.erdeDunkel);
            g.fillRect(x, y + b - 3, b, 3);
            g.fillRect(x + b - 2, y, 2, b);
            zeichneHieroglyphe(g, x + 14, y + 18, nr, land.erdeDunkel);
        } else {
            g.setFill(land.erdeDunkel);
            g.fillOval(x + 5 + nr * 3, y + 26, 13, 8);
            Grafik.zeichneLinie(g, land.erdeDunkel, 3, x + nr * 8, y + 12, x + 12 + nr * 5, y + 24, x + 6 + nr * 7, y + 45);
            Grafik.zeichneLinie(g, land.erdeDunkel, 2, x + 12 + nr * 5, y + 24, x + 34, y + 38);
        }
        if (!oben) {
            return;
        }
        g.setFill(land.gras);
        g.fillRect(x, y, b, 10);
        for (int i = 0; i < 3; i++) {
            if (land.welt == 2) {
                // Kleine Sandwehen
                g.fillOval(x + i * 15 - 3, y + 5 + i % 2 * 2, 21, 9);
            } else {
                // Moos hängt nach unten
                Grafik.zeichneFlaeche(g, land.gras, x + i * 15, y + 9, x + i * 15 + 15, y + 9,
                        x + i * 15 + 7 + nr, y + 16 + (i + nr) % 3 * 3);
            }
        }
        g.setFill(land.grasHell);
        g.fillRect(x, y, b, 5);
    }

    private static void zeichneHieroglyphe(GraphicsContext g, double x, double y, int nr, Color farbe) {
        g.setStroke(farbe);
        g.setLineWidth(2);
        switch (nr) {
            case 0 -> {
                // Auge
                g.strokeOval(x, y + 4, 17, 9);
                g.setFill(farbe);
                g.fillOval(x + 6, y + 6, 5, 5);
                g.strokeLine(x + 4, y + 13, x + 2, y + 19);
            }
            case 1 -> {
                // Lebenszeichen: ein Kreuz mit Schlaufe
                g.strokeOval(x + 5, y, 7, 8);
                g.strokeLine(x + 8.5, y + 8, x + 8.5, y + 20);
                g.strokeLine(x + 3, y + 11, x + 14, y + 11);
            }
            case 2 -> g.strokePolyline(new double[] {x, x + 4, x + 8, x + 12, x + 16},
                    new double[] {y + 11, y + 6, y + 11, y + 6, y + 11}, 5);
            default -> { }
        }
    }

    /** Welt 2: Speerspitzen aus Gold in einer Steinplatte. Welt 3: Dornenranken mit Gift. */
    public static void zeichneStacheln(GraphicsContext g, double x, double y, Landschaft land) {
        if (land.welt == 2) {
            for (int i = 0; i < 4; i++) {
                double mitte = x + 6 + i * 11;
                double hoehe = i % 2 == 0 ? 28 : 22;
                g.setFill(Color.web("#7a4a2a"));
                g.fillRect(mitte - 1.5, y - hoehe + 10, 3, hoehe - 10);
                Grafik.zeichneFlaeche(g, GOLD, mitte - 5, y - hoehe + 12, mitte, y - hoehe, mitte + 5, y - hoehe + 12);
                Grafik.zeichneFlaeche(g, Color.web("#fff0b0"), mitte - 3, y - hoehe + 11, mitte, y - hoehe, mitte, y - hoehe + 11);
                g.setFill(Color.web("#b3202c"));
                g.fillOval(mitte - 2, y - hoehe + 11, 4, 4);
            }
            g.setFill(land.erdeDunkel);
            g.fillRoundRect(x, y - 6, 45, 6, 3, 3);
            g.setFill(TUERKIS);
            g.fillRect(x + 3, y - 4, 39, 2);
            return;
        }
        Color ranke = Color.web("#2a141f");
        Grafik.zeichneLinie(g, ranke, 6, x + 1, y - 2, x + 9, y - 13, x + 18, y - 5, x + 27, y - 15, x + 36, y - 5, x + 44, y - 10);
        for (int i = 0; i < 6; i++) {
            double fuss = x + 4 + i * 7.5;
            double spitze = y - 20 - i % 3 * 5;
            Grafik.zeichneFlaeche(g, Color.web("#3d1c2b"), fuss - 4, y - 5, fuss + (i % 2 == 0 ? -3 : 5), spitze, fuss + 4, y - 5);
            Grafik.zeichneFlaeche(g, Color.web("#d4203c"), fuss - 1.5, spitze + 7,
                    fuss + (i % 2 == 0 ? -3 : 5), spitze, fuss + 2, spitze + 7);
        }
        // Gifttropfen leuchten
        g.setFill(Color.web("#a6ff4d"));
        g.fillOval(x + 12, y - 9, 4, 5);
        g.fillOval(x + 30, y - 11, 4, 5);
    }

    /** Welt 2: ein goldener Käfer. Welt 3: ein leuchtender Pilz. */
    public static void zeichneTrampolin(GraphicsContext g, double x, double y, Landschaft land) {
        if (land.welt == 2) {
            for (int i = 0; i < 3; i++) {
                Grafik.zeichneLinie(g, DUNKEL, 2, x + 12 + i * 10, y + 14, x + 6 + i * 16, y + 20);
            }
            g.setFill(Color.web("#14776d"));
            g.fillArc(x + 1, y, 43, 34, 0, 180, ArcType.ROUND);
            g.setFill(TUERKIS);
            g.fillArc(x + 4, y + 1, 37, 28, 0, 180, ArcType.ROUND);
            Grafik.zeichneLinie(g, GOLD, 2, x + 22.5, y + 1, x + 22.5, y + 16);
            g.setFill(GOLD);
            g.fillOval(x + 17, y - 3, 11, 9);
            g.fillRoundRect(x + 2, y + 14, 41, 4, 4, 4);
            return;
        }
        g.setFill(Color.web("#cbb8a8"));
        g.fillRoundRect(x + 16, y + 6, 13, 14, 6, 6);
        g.setFill(Color.web("#c04dff", 0.25));
        g.fillOval(x - 6, y - 10, 57, 32);
        g.setFill(Color.web("#6b2a8f"));
        g.fillArc(x, y - 3, 45, 28, 0, 180, ArcType.ROUND);
        g.setFill(Color.web("#d98cff"));
        g.fillOval(x + 8, y + 2, 7, 5);
        g.fillOval(x + 20, y - 1, 8, 6);
        g.fillOval(x + 32, y + 3, 6, 4);
    }

    /** Welt 2: Ziegel aus Sandstein mit Goldrand. Welt 3: schwarzer Stein mit roter Rune. */
    public static void zeichneZiegel(GraphicsContext g, double x, double y, Landschaft land) {
        boolean wueste = land.welt == 2;
        g.setFill(Color.web(wueste ? "#8a5a2a" : "#0f0a10"));
        g.fillRect(x, y, 45, 45);
        g.setFill(Color.web(wueste ? "#e0b265" : "#352b38"));
        for (int i = 0; i < 2; i++) {
            g.fillRect(x + 1, y + 2 + i * 22, i == 0 ? 25 : 14, 20);
            g.fillRect(x + (i == 0 ? 28 : 17), y + 2 + i * 22, i == 0 ? 16 : 27, 20);
        }
        if (wueste) {
            zeichneHieroglyphe(g, x + 5, y + 2, 0, Color.web("#9c6a30"));
            zeichneHieroglyphe(g, x + 22, y + 23, 1, Color.web("#9c6a30"));
        } else {
            Grafik.zeichneLinie(g, Color.web("#e0304a"), 2, x + 22, y + 9, x + 30, y + 22, x + 22, y + 36, x + 15, y + 22, x + 22, y + 9);
            Grafik.zeichneLinie(g, Color.web("#e0304a"), 2, x + 22, y + 9, x + 22, y + 36);
        }
    }

    /** Welt 2: fliegender Teppich oder rissige Steinplatte. Welt 3: Wurzel oder morsches Holz mit Pilzen. */
    public static void zeichnePlattform(GraphicsContext g, double x, double y, boolean morsch, Landschaft land) {
        if (land.welt == 2 && !morsch) {
            // Der Rand vom Teppich wellt sich
            double w = Math.sin(x / 14 + y / 14) * 2.5;
            Grafik.zeichneFlaeche(g, Color.web("#7d1f3a"), x, y, x + 90, y, x + 92, y + 9 + w, x + 68, y + 12 - w,
                    x + 45, y + 9 + w, x + 22, y + 12 - w, x - 2, y + 9 + w);
            g.setFill(Color.web("#c23a55"));
            g.fillRect(x, y, 90, 5);
            for (int i = 0; i < 5; i++) {
                double mitte = x + 10 + i * 17.5;
                Grafik.zeichneFlaeche(g, GOLD, mitte - 5, y + 5, mitte, y + 1, mitte + 5, y + 5, mitte, y + 9);
            }
            for (int i = 0; i < 4; i++) {
                Grafik.zeichneLinie(g, GOLD, 1.5, x - 1, y + 2 + i * 2, x - 7, y + 4 + i * 2 + w);
                Grafik.zeichneLinie(g, GOLD, 1.5, x + 91, y + 2 + i * 2, x + 97, y + 4 + i * 2 - w);
            }
        } else if (land.welt == 2) {
            Grafik.zeichneFlaeche(g, Color.web("#a8763a"), x, y, x + 90, y, x + 86, y + 13, x + 70, y + 16, x + 48, y + 12,
                    x + 25, y + 17, x + 5, y + 13);
            g.setFill(Color.web("#eccb8b"));
            g.fillRect(x, y, 90, 5);
            Grafik.zeichneLinie(g, Color.web("#5a3a1c"), 1.6, x + 20, y, x + 27, y + 7, x + 23, y + 15);
            Grafik.zeichneLinie(g, Color.web("#5a3a1c"), 1.6, x + 62, y, x + 55, y + 6, x + 60, y + 13);
        } else if (!morsch) {
            Grafik.zeichneLinie(g, Color.web("#3a261c"), 9, x + 4, y + 10, x + 26, y + 11, x + 48, y + 8, x + 86, y + 11);
            Grafik.zeichneLinie(g, Color.web("#6e4a33"), 7, x + 4, y + 4, x + 86, y + 4);
            Grafik.zeichneLinie(g, Color.web("#3a261c"), 3, x + 15, y + 12, x + 10, y + 24);
            Grafik.zeichneLinie(g, Color.web("#3a261c"), 3, x + 66, y + 12, x + 72, y + 26);
            g.setFill(land.grasHell);
            g.fillRoundRect(x + 8, y - 1, 74, 4, 4, 4);
        } else {
            Grafik.zeichneFlaeche(g, Color.web("#2b2226"), x, y, x + 90, y, x + 84, y + 10, x + 74, y + 7, x + 60, y + 16,
                    x + 44, y + 9, x + 30, y + 17, x + 14, y + 8, x + 4, y + 12);
            g.setFill(Color.web("#6b5a52"));
            g.fillRect(x, y, 90, 4);
            for (int i = 0; i < 3; i++) {
                g.setFill(Color.web("#b6e05a"));
                g.fillArc(x + 12 + i * 28, y - 6, 13, 11, 0, 180, ArcType.ROUND);
                g.setFill(Color.web("#d6cfa8"));
                g.fillRect(x + 17 + i * 28, y - 1, 3, 4);
            }
        }
    }
}
