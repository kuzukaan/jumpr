package jumpr;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.ArcType;

/** Der Hintergrund von Welt 3: Der riesige Weltenbaum verfault von Level zu Level. Über der Arena wacht ein Auge. */
public class HintergrundBaum {

    public static void zeichne(GraphicsContext g, Landschaft land, double kameraX, double zeit) {
        if (land == Landschaft.AUGE) {
            zeichneAugenhimmel(g, zeit);
            zeichneHuegel(g, land, kameraX);
            return;
        }
        // 0 ist gesund, 3 ist tot
        int faeule = land.ordinal() - Landschaft.WELTENBAUM.ordinal();
        g.setFill(land.sonne.deriveColor(0, 1, 1, 0.22));
        g.fillOval(220, 150, 520, 330);
        g.fillOval(320, 230, 320, 200);
        g.setFill(land.wolken.deriveColor(0, 1, 1, 0.5));
        for (int i = 0; i < 12; i++) {
            g.fillOval(-100 + i * 260 - kameraX * 0.06, 60 + i % 4 * 50, 230, 26 + i % 3 * 12);
        }
        // Ferne Berge im Nebel
        for (int i = 0; i < 14; i++) {
            double x = -160 + i * 230 - kameraX * 0.1;
            Grafik.zeichneFlaeche(g, land.hinten.interpolate(land.himmelUnten, 0.5), x, 450, x + 110, 270 + i % 3 * 30,
                    x + 190, 330, x + 270, 450);
        }
        zeichneWeltenbaum(g, land, 520 - kameraX * 0.05, faeule, zeit);
        zeichneHuegel(g, land, kameraX);
        zeichneBlaetter(g, faeule, zeit);
    }

    private static void zeichneHuegel(GraphicsContext g, Landschaft land, double kameraX) {
        for (int i = 0; i < 16; i++) {
            double x = -200 + i * 300 - kameraX * 0.35;
            g.setFill(land.hinten);
            g.fillOval(x, 385 + i % 2 * 14, 420, 200);
        }
        for (int i = 0; i < 20; i++) {
            double x = -120 + i * 270 - kameraX * 0.6;
            g.setFill(land.vorne);
            g.fillOval(x, 415 + i % 3 * 8, 340, 150);
            zeichneBusch(g, land, x + 160, 424 + i % 3 * 8, i);
        }
    }

    /** Gesund ist es ein runder Busch, später nur noch ein Gerippe aus Dornen. */
    private static void zeichneBusch(GraphicsContext g, Landschaft land, double x, double y, int nr) {
        boolean kahl = land == Landschaft.TOTER_BAUM || land == Landschaft.AUGE;
        if (kahl) {
            Color ast = Color.web("#0b070c");
            Grafik.zeichneLinie(g, ast, 7, x, y + 12, x + 4, y - 30, x - 6, y - 62);
            Grafik.zeichneLinie(g, ast, 4, x + 3, y - 24, x + 28, y - 52, x + 24, y - 74);
            Grafik.zeichneLinie(g, ast, 3, x, y - 40, x - 26, y - 58);
            return;
        }
        for (int i = 0; i < 4; i++) {
            g.setFill(i % 2 == 0 ? land.vorne.brighter() : land.gras.interpolate(land.vorne, 0.5));
            g.fillOval(x - 38 + i * 18, y - 22 - (i + nr) % 3 * 7, 36, 34);
        }
    }

    private static void zeichneWeltenbaum(GraphicsContext g, Landschaft land, double x, int faeule, double zeit) {
        Color rinde = Color.web("#6b4128").interpolate(Color.web("#140d12"), faeule / 3.2);
        Color rindeHell = rinde.interpolate(Color.web(faeule < 2 ? "#c98a4a" : "#5a3a4a"), 0.35);
        // Dicke Äste nach links und rechts
        double[][] aeste = {{190, 250, 40}, {165, 200, 100}, {225, 175, 150}, {150, 120, 178}, {120, 285, 20}};
        for (double[] ast : aeste) {
            for (int seite = -1; seite <= 1; seite += 2) {
                double endeY = 260 - ast[1] * 0.75;
                Grafik.zeichneLinie(g, rinde, 20, x, 270 - ast[2] * 0.3, x + seite * ast[0] * 0.45, endeY + 40);
                Grafik.zeichneLinie(g, rinde, 12, x + seite * ast[0] * 0.45, endeY + 40, x + seite * ast[0], endeY);
                Grafik.zeichneLinie(g, rinde, 6, x + seite * ast[0], endeY, x + seite * (ast[0] + 50), endeY - 26);
                Grafik.zeichneLinie(g, rinde, 4, x + seite * ast[0], endeY, x + seite * (ast[0] + 44), endeY + 22);
                Grafik.zeichneLinie(g, rinde, 3, x + seite * ast[0] * 0.7, endeY + 20, x + seite * (ast[0] * 0.7 + 30), endeY + 54);
            }
        }
        zeichneKrone(g, land, x, faeule, zeit);
        // Der Stamm wird unten breit und läuft in Wurzeln aus
        g.setFill(rinde);
        g.beginPath();
        g.moveTo(x - 44, 180);
        g.bezierCurveTo(x - 50, 300, x - 54, 360, x - 190, 440);
        g.lineTo(x + 190, 440);
        g.bezierCurveTo(x + 54, 360, x + 50, 300, x + 44, 180);
        g.closePath();
        g.fill();
        for (int i = -4; i <= 4; i++) {
            Grafik.zeichneLinie(g, rindeHell, 3, x + i * 9, 200 + Math.abs(i) * 6, x + i * 10, 330, x + i * 34, 432);
        }
        if (faeule < 2) {
            g.setFill(Color.web("#5f8f3f", 0.45));
            g.fillOval(x - 48, 330, 34, 60);
            g.fillOval(x + 12, 300, 30, 74);
        } else {
            // Faule Löcher im Stamm, aus denen Gift läuft
            for (int i = 0; i < 4; i++) {
                double lochX = x - 32 + i * 17;
                double lochY = 255 + i % 2 * 62;
                g.setFill(Color.web("#050305"));
                g.fillOval(lochX - 9, lochY, 20, 28);
                Grafik.zeichneLinie(g, Color.web("#9fdc3a", 0.7), 3, lochX, lochY + 24, lochX + 2, lochY + 48 + Math.sin(zeit + i) * 6);
            }
        }
        // Das goldene Siegel und die leuchtende Tür, beide erlöschen langsam
        double licht = 1 - faeule * 0.3;
        g.setFill(Color.web("#3a2416"));
        g.fillOval(x - 27, 268, 54, 54);
        g.setStroke(Color.web("#ffd36b", licht));
        g.setLineWidth(3);
        g.strokeOval(x - 24, 271, 48, 48);
        g.setLineWidth(1.8);
        for (int i = 0; i < 6; i++) {
            double w = Math.toRadians(i * 60);
            g.strokeOval(x - 8 + Math.cos(w) * 10, 287 + Math.sin(w) * 10, 16, 16);
        }
        g.setFill(Color.web(faeule < 3 ? "#ffb347" : "#d4203c", 0.28));
        g.fillOval(x - 32, 372, 64, 72);
        g.setFill(Color.web(faeule < 3 ? "#ffe9a3" : "#ff4a3a", licht));
        g.fillArc(x - 11, 392, 22, 44, 0, 180, ArcType.ROUND);
        g.fillRect(x - 11, 413, 22, 26);
    }

    /** Die Blätter: zuerst dicht und grün, dann braun mit Löchern, am Ende keine mehr. */
    private static void zeichneKrone(GraphicsContext g, Landschaft land, double x, int faeule, double zeit) {
        String[][] farben = {{"#2f5f2f", "#477f38", "#6fa346"}, {"#4a4a22", "#6e6a2c", "#a08a3a"}, {"#2e2526", "#443432", "#5f4a38"}};
        if (faeule == 3) {
            // Nur noch Fetzen hängen an den Ästen
            for (int i = 0; i < 14; i++) {
                double fetzen = x - 260 + i * 40;
                Grafik.zeichneLinie(g, Color.web("#1c1218"), 3, fetzen, 70 + i * 37 % 60, fetzen + Math.sin(zeit + i) * 6, 112 + i * 37 % 60);
            }
            return;
        }
        int abstand = 1 + faeule;
        for (int schicht = 0; schicht < 3; schicht++) {
            g.setFill(Color.web(farben[faeule][schicht]));
            for (int i = 0; i < 46; i += abstand) {
                double w = i * 2.399;
                double weit = Math.sqrt(i / 46.0);
                double px = x + Math.cos(w) * weit * (285 - schicht * 22);
                double py = 96 + Math.sin(w) * weit * 92 - schicht * 15 + Math.sin(zeit + i) * 1.5;
                double r = 44 - schicht * 11 - i % 4 * 3;
                g.fillOval(px - r, py - r * 0.72, r * 2, r * 1.44);
            }
        }
    }

    private static void zeichneBlaetter(GraphicsContext g, int faeule, double zeit) {
        String[] farben = {"#a8d65a", "#d9a03a", "#6b4a3a", "#ff4a2a"};
        for (int i = 0; i < 34; i++) {
            double fall = (zeit * (26 + i % 5 * 9) + i * 83) % 500;
            // In 3-4 sind es Funken, sie steigen nach oben
            double y = faeule == 3 ? 480 - fall : fall;
            double x = (i * 151 + Math.sin(zeit * 1.5 + i) * 34 + Main.BREITE) % Main.BREITE;
            g.setFill(Color.web(farben[faeule], 0.85));
            if (faeule == 3) {
                g.fillOval(x, y, 3, 3);
            } else {
                g.save();
                g.translate(x, y);
                g.rotate(zeit * 90 + i * 40);
                g.fillOval(-5, -2.5, 10, 5);
                g.restore();
            }
        }
    }

    /** Der Himmel über der letzten Arena: rote Wolken, gefallene Engel und das große Auge. */
    private static void zeichneAugenhimmel(GraphicsContext g, double zeit) {
        for (int i = 0; i < 34; i++) {
            double x = (i * 97 + zeit * (4 + i % 3 * 3)) % 1160 - 160;
            boolean rand = x < 170 || x > 640;
            g.setFill(Color.web(rand ? i % 2 == 0 ? "#8a1a10" : "#4a0d0d" : i % 2 == 0 ? "#d9c6b8" : "#8f8088", 0.45));
            g.fillOval(x, 20 + i * 53 % 300, 210, 74);
        }
        double blick = Math.sin(zeit * 0.8) * 26;
        // Lichtschein nach unten
        Grafik.zeichneFlaeche(g, Color.web("#ffe98a", 0.13), 400, 180, 560, 180, 720, 450, 240, 450);
        // Goldene Krone aus Strahlen
        Color gold = Color.web("#ffb52e");
        double[][] strahlen = {{480, 118, 480, 8}, {380, 134, 318, 62}, {580, 134, 642, 62}, {292, 176, 178, 150}, {668, 176, 782, 150}};
        for (double[] s : strahlen) {
            Grafik.zeichneFlaeche(g, gold, s[0] - 11, s[1] + 6, s[2], s[3], s[0] + 11, s[1] + 6);
        }
        // Lidrand, Augapfel und Iris
        zeichneAuge(g, gold, 480, 192, 214, 92);
        zeichneAuge(g, Color.web("#f0dfe0"), 480, 192, 198, 80);
        zeichneAuge(g, Color.web("#fff8f4"), 480, 196, 180, 66);
        double ix = 480 + blick;
        g.setFill(Color.web("#5a0f5a"));
        g.fillOval(ix - 53, 139, 106, 106);
        g.setFill(Color.web("#d42ad0"));
        g.fillOval(ix - 48, 144, 96, 96);
        for (int i = 0; i < 20; i++) {
            double w = Math.PI * 2 * i / 20;
            Grafik.zeichneLinie(g, Color.web("#ff9af0", 0.7), 2, ix + Math.cos(w) * 27, 192 + Math.sin(w) * 27,
                    ix + Math.cos(w) * 43, 192 + Math.sin(w) * 43);
        }
        g.setFill(Color.web("#ffc83d"));
        g.fillOval(ix - 25, 167, 50, 50);
        g.setFill(Color.web("#12060f"));
        g.fillOval(ix - 18, 174, 36, 36);
        g.setFill(Color.WHITE);
        g.fillOval(ix - 31, 156, 15, 15);
        // Kleine gefallene Engel fliegen um das Auge
        for (int i = 0; i < 5; i++) {
            double w = zeit * 0.3 + i * 1.257;
            double x = 480 + Math.cos(w) * 380;
            double y = 200 + Math.sin(w) * 120;
            double schlag = Math.sin(zeit * 7 + i) * 7;
            Grafik.zeichneFlaeche(g, Color.web("#f3efe8"), x, y, x - 22, y - 12 - schlag, x - 14, y + 5);
            Grafik.zeichneFlaeche(g, Color.web("#f3efe8"), x, y, x + 22, y - 12 - schlag, x + 14, y + 5);
            Grafik.zeichneFlaeche(g, Color.web("#d9d0c8"), x - 5, y - 3, x + 5, y - 3, x + 3, y + 17, x - 3, y + 17);
            g.fillOval(x - 4, y - 11, 8, 8);
            g.setStroke(gold);
            g.setLineWidth(1.5);
            g.strokeOval(x - 6, y - 17, 12, 4);
        }
    }

    /** Eine Mandelform. */
    private static void zeichneAuge(GraphicsContext g, Color farbe, double x, double y, double breit, double hoch) {
        g.setFill(farbe);
        g.beginPath();
        g.moveTo(x - breit, y);
        g.quadraticCurveTo(x, y - hoch * 1.7, x + breit, y);
        g.quadraticCurveTo(x, y + hoch * 1.5, x - breit, y);
        g.fill();
    }
}
