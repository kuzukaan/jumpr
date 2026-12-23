package jumpr;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.ArcType;

/** Zeichnet alles Lebendige aus Welt 2: Monster, Bosse und den Wolf Gundi. */
public class WuestenGrafik {

    private static final Color BLUT = Color.web("#b3121f");
    private static final Color KNOCHEN = Color.web("#efe6d0");
    private static final Color DUNKEL = Color.web("#1d1416");
    private static final Color GOLD = Color.web("#f2c14e");

    /** Ein Mensch mit einem Parasiten im Kopf, 32 x 54 Pixel. */
    public static void zeichneParasit(GraphicsContext g, double x, double y, boolean nachRechts, double zeit) {
        Grafik.beginne(g, x, y, 32, nachRechts);
        double s = Math.sin(zeit * 6) * 5;
        Color haut = Color.web("#9fae7c");
        Color hautDunkel = Color.web("#6d7d52");
        Color stoff = Color.web("#6b4a3a");
        // Beine mit zerrissener Hose, hinterer Arm
        Grafik.zeichneLinie(g, hautDunkel, 5, 13, 36, 11 - s, 45, 9 - s, 52);
        Grafik.zeichneLinie(g, haut, 5, 18, 36, 20 + s, 45, 21 + s, 52);
        Grafik.zeichneFlaeche(g, stoff, 9, 32, 23, 32, 24 + s / 2, 44, 19, 41, 16, 45, 12, 41, 8 - s / 2, 45);
        Grafik.zeichneLinie(g, hautDunkel, 4, 13, 21, 23, 25 + s / 2, 31, 22 + s / 2);
        // Gebeugter Körper mit offener Wunde und Rippen
        Grafik.zeichneFlaeche(g, haut, 8, 18, 22, 16, 24, 34, 9, 35);
        Grafik.zeichneFlaeche(g, stoff, 7, 17, 13, 16, 14, 29, 10, 35, 8, 34);
        g.setFill(BLUT);
        g.fillOval(14, 22, 9, 10);
        for (int i = 0; i < 3; i++) {
            Grafik.zeichneLinie(g, KNOCHEN, 1.2, 15, 24 + i * 3, 22, 23.5 + i * 3);
        }
        // Kopf, aus dem oben der Parasit wächst
        g.setFill(haut);
        g.fillOval(12, 3, 17, 16);
        g.setFill(DUNKEL);
        g.fillArc(18, 10, 12, 9, 180, 180, ArcType.ROUND);
        g.setFill(Color.web("#ffe14d"));
        g.fillOval(22, 7, 4, 4);
        for (int i = 0; i < 4; i++) {
            double w = Math.sin(zeit * 5 + i * 1.6) * 5;
            Grafik.zeichneLinie(g, Color.web("#8f2a4a"), 3.4 - i * 0.3, 14 + i * 3, 6, 9 + i * 5 + w / 2, -5, 5 + i * 8 + w, -13 - i % 2 * 5);
            g.setFill(Color.web("#ff7aa0"));
            g.fillOval(3 + i * 8 + w, -16 - i % 2 * 5, 4.5, 4.5);
        }
        g.setFill(Color.web("#c23a62"));
        g.fillOval(12, -1, 14, 9);
        g.setFill(Color.WHITE);
        g.fillOval(17, 1, 5, 5);
        g.setFill(DUNKEL);
        g.fillOval(19, 2, 2.5, 3);
        // Vorderer Arm mit Krallen
        Grafik.zeichneLinie(g, haut, 4.4, 17, 21, 26, 27 - s / 2, 34, 23 - s / 2);
        for (int i = -1; i <= 1; i++) {
            Grafik.zeichneLinie(g, KNOCHEN, 1.4, 34, 23 - s / 2, 39, 23 - s / 2 + i * 3);
        }
        g.restore();
    }

    /** Eine Dämonenspinne mit Hörnern und einem Totenkopf auf dem Rücken, 56 x 36 Pixel. */
    public static void zeichneSpinne(GraphicsContext g, double x, double y, boolean nachRechts, double zeit) {
        Grafik.beginne(g, x, y, 56, nachRechts);
        Color panzer = Color.web("#2a1524");
        for (int i = 0; i < 4; i++) {
            double heben = Math.sin(zeit * 14 + i * 1.7) * 3;
            // Vier Beine auf jeder Seite, jedes mit Knie
            Grafik.zeichneLinie(g, Color.web("#1a0d17"), 3, 30, 20, 14 + i * 13, -2 + heben, 4 + i * 16, 35 + Math.min(0, heben));
            Grafik.zeichneLinie(g, Color.web("#5a2038"), 3.4, 32, 22, 10 + i * 14, 4 - heben, -3 + i * 19, 36 - Math.max(0, heben));
        }
        // Hinterleib mit Totenkopf
        g.setFill(panzer);
        g.fillOval(0, 2, 31, 27);
        g.setFill(Color.web("#4a1f38"));
        g.fillOval(3, 4, 22, 14);
        g.setFill(Color.web("#e8d9c0"));
        g.fillOval(8, 7, 13, 11);
        g.fillRect(11, 15, 7, 5);
        g.setFill(DUNKEL);
        g.fillOval(10, 10, 4, 4);
        g.fillOval(15.5, 10, 4, 4);
        // Kopf mit Hörnern, vielen Augen und Giftzähnen
        g.setFill(panzer);
        g.fillOval(26, 9, 25, 20);
        Grafik.zeichneFlaeche(g, KNOCHEN, 33, 12, 30, 0, 39, 10);
        Grafik.zeichneFlaeche(g, KNOCHEN, 42, 11, 47, -2, 48, 13);
        g.setFill(Color.web("#ff2f3f"));
        g.fillOval(37, 14, 6, 6);
        g.fillOval(44, 14, 5, 5);
        g.fillOval(34, 20, 3, 3);
        g.fillOval(41, 22, 3, 3);
        g.fillOval(47, 20, 2.5, 2.5);
        g.setFill(Color.web("#ffd0a0"));
        g.fillOval(39, 15, 2, 2);
        Grafik.zeichneFlaeche(g, KNOCHEN, 40, 27, 45, 27, 43, 35);
        Grafik.zeichneFlaeche(g, KNOCHEN, 46, 26, 50, 25, 50, 34);
        g.restore();
    }

    /** Eine Schlange mit Federflügeln, 66 x 28 Pixel. */
    public static void zeichneSchlange(GraphicsContext g, double x, double y, boolean nachRechts, double zeit) {
        Grafik.beginne(g, x, y, 66, nachRechts);
        double schlag = Math.sin(zeit * 11) * 13;
        zeichneFederfluegel(g, 38, 10, schlag, Color.web("#0f6e66"));
        for (int i = 0; i < 17; i++) {
            double px = -8 + i * 3.6;
            double py = 15 + Math.sin(zeit * 6 - i * 0.6) * 6 * (1 - i / 22.0);
            double r = 2 + Math.min(i, 9) * 0.62;
            g.setFill(Color.web(i % 3 == 0 ? "#f2c14e" : "#1f9c8c"));
            g.fillOval(px - r, py - r, r * 2, r * 2);
            g.setFill(Color.web("#ffe9a8", 0.6));
            g.fillOval(px - r * 0.6, py + r * 0.2, r * 1.2, r * 0.7);
        }
        zeichneFederfluegel(g, 34, 13, schlag, Color.web("#2bd0b8"));
        // Kopf mit breiter Haube wie eine Kobra
        double kopfY = 12 + Math.sin(zeit * 6 - 10) * 2;
        Grafik.zeichneFlaeche(g, Color.web("#14776d"), 47, kopfY - 2, 52, kopfY - 13, 61, kopfY - 10, 62, kopfY + 10, 52, kopfY + 12);
        Grafik.zeichneFlaeche(g, GOLD, 51, kopfY - 6, 58, kopfY - 6, 57, kopfY + 7, 52, kopfY + 6);
        g.setFill(Color.web("#1f9c8c"));
        g.fillOval(54, kopfY - 7, 18, 12);
        g.setFill(Color.web("#ff3b3b"));
        g.fillOval(63, kopfY - 5, 4.5, 4);
        Grafik.zeichneFlaeche(g, KNOCHEN, 66, kopfY + 3, 69, kopfY + 3, 67, kopfY + 10);
        Grafik.zeichneLinie(g, BLUT, 1.4, 71, kopfY, 78, kopfY + 1, 82, kopfY - 2);
        Grafik.zeichneLinie(g, BLUT, 1.4, 78, kopfY + 1, 82, kopfY + 4);
        g.restore();
    }

    private static void zeichneFederfluegel(GraphicsContext g, double x, double y, double schlag, Color farbe) {
        for (int i = 0; i < 4; i++) {
            Grafik.zeichneFlaeche(g, i % 2 == 0 ? farbe : farbe.brighter(), x, y, x - 8 - i * 7, y - 26 + i * 5 - schlag,
                    x - 14 - i * 7, y - 18 + i * 6 - schlag, x - 6, y + 4);
        }
    }

    /**
     * Ein Wurm entlang einer Kurve mit vier Punkten (x und y im Wechsel). Er wird zum Kopf hin dünner,
     * "aussen" (1 oder -1) sagt, auf welcher Seite die Stacheln sind.
     */
    private static void zeichneWurm(GraphicsContext g, double dicke, int aussen, Color haut, double... k) {
        double winkel = 0;
        double r = dicke;
        for (int i = 0; i <= 30; i++) {
            double t = i / 30.0;
            double u = 1 - t;
            double px = u * u * u * k[0] + 3 * u * u * t * k[2] + 3 * u * t * t * k[4] + t * t * t * k[6];
            double py = u * u * u * k[1] + 3 * u * u * t * k[3] + 3 * u * t * t * k[5] + t * t * t * k[7];
            // Die Richtung der Kurve an dieser Stelle
            double rx = 3 * u * u * (k[2] - k[0]) + 6 * u * t * (k[4] - k[2]) + 3 * t * t * (k[6] - k[4]);
            double ry = 3 * u * u * (k[3] - k[1]) + 6 * u * t * (k[5] - k[3]) + 3 * t * t * (k[7] - k[5]);
            winkel = Math.toDegrees(Math.atan2(ry, rx));
            r = dicke * (1 - 0.3 * t);
            g.save();
            g.translate(px, py);
            g.rotate(winkel);
            g.scale(1, aussen);
            // Schuppen mit Stacheln außen, helle Ringe am Bauch
            Grafik.zeichneFlaeche(g, haut.darker().darker(), -8, -r + 2, -13, -r - 9, 7, -r + 2);
            g.setFill(haut.darker().darker());
            g.fillOval(-r * 0.6 - 1.5, -r - 1.5, r * 1.2 + 3, r * 2 + 3);
            g.setFill(i % 2 == 0 ? haut : haut.deriveColor(0, 1, 0.9, 1));
            g.fillOval(-r * 0.6, -r, r * 1.2, r * 2);
            g.setFill(haut.brighter());
            g.fillOval(-r * 0.45, r * 0.1, r * 0.9, r * 0.8);
            if (i % 2 == 0) {
                Grafik.zeichneFlaeche(g, haut.darker(), -7, -r * 0.45, -10, -r * 0.8, 6, -r * 0.5, 2, -r * 0.2);
            }
            g.restore();
        }
        // Rundes Maul voller Zähne
        g.save();
        g.translate(k[6], k[7]);
        g.rotate(winkel);
        double m = r * 1.18;
        g.setFill(haut.darker());
        g.fillOval(-m * 0.55, -m, m * 1.3, m * 2);
        g.setFill(haut.brighter());
        g.fillOval(-m * 0.35, -m * 0.92, m * 1.15, m * 1.84);
        g.setFill(Color.web("#3a0d14"));
        g.fillOval(-m * 0.15, -m * 0.74, m * 0.9, m * 1.48);
        for (int i = 0; i < 16; i++) {
            double w = Math.PI * 2 * i / 16;
            double cx = m * 0.3;
            Grafik.zeichneLinie(g, KNOCHEN, 1.8, cx + Math.cos(w) * m * 0.44, Math.sin(w) * m * 0.72,
                    cx + Math.cos(w) * m * 0.14, Math.sin(w) * m * 0.26);
        }
        g.restore();
    }

    /** Der Riesenwurm aus 2-2. "draussen" von 0 bis 1 sagt, wie weit er aus dem Sand schaut. */
    public static void zeichneRiesenwurm(GraphicsContext g, double mitte, double boden, double draussen, double zeit) {
        double tief = (1 - draussen) * 190;
        double w = Math.sin(zeit * 3) * 8;
        g.save();
        // Alles unter dem Boden ist nicht zu sehen
        g.beginPath();
        g.rect(mitte - 200, boden - 300, 400, 302);
        g.clip();
        zeichneWurm(g, 34, -1, Color.web("#c98a58"), mitte + 38, boden + 30 + tief, mitte + 62, boden - 120 + tief,
                mitte + 10 + w, boden - 180 + tief, mitte - 50 + w, boden - 62 + tief + w);
        g.restore();
        zeichneStaub(g, mitte + 32, boden, draussen < 1 ? zeit : 0);
    }

    /** Aufgewirbelter Sand. Bei Zeit 0 ist nichts zu sehen. */
    public static void zeichneStaub(GraphicsContext g, double mitte, double boden, double zeit) {
        if (zeit <= 0) {
            return;
        }
        for (int i = 0; i < 12; i++) {
            double hoch = Math.abs(Math.sin(zeit * 9 + i * 1.3)) * 26;
            double groesse = 8 + i % 4 * 4;
            g.setFill(Color.web(i % 2 == 0 ? "#f0cf94" : "#c99a5a", 0.8));
            g.fillOval(mitte - 62 + i * 10.5, boden - hoch - groesse / 2, groesse, groesse);
        }
    }

    /** Der Boss von Welt 2: zwei Wurmköpfe und oben drauf der Ritter. mitte und boden sind seine Füße. */
    public static void zeichneWeltenboss(GraphicsContext g, double mitte, double boden, boolean nachRechts, double zeit) {
        Color haut = Color.web("#8f5a7a");
        double w = Math.sin(zeit * 2.4) * 9;
        // Schwanz und dicker Körper in Windungen
        for (int i = 0; i < 9; i++) {
            double r = 34 - Math.abs(i - 4) * 4.5;
            double px = mitte - 64 + i * 16;
            double py = boden - r + 2;
            g.setFill(haut.darker().darker());
            g.fillOval(px - r - 2, py - r - 2, r * 2 + 4, r * 2 + 4);
            g.setFill(i % 2 == 0 ? haut : haut.deriveColor(0, 1, 0.88, 1));
            g.fillOval(px - r, py - r, r * 2, r * 2);
            g.setFill(haut.brighter());
            g.fillOval(px - r * 0.6, py + r * 0.2, r * 1.2, r * 0.7);
        }
        zeichneWurm(g, 24, -1, haut, mitte - 26, boden - 30, mitte - 40, boden - 150 + w,
                mitte - 100, boden - 170 - w, mitte - 92 - w / 2, boden - 82 + w);
        zeichneWurm(g, 24, 1, haut, mitte + 26, boden - 30, mitte + 40, boden - 150 - w,
                mitte + 100, boden - 170 + w, mitte + 92 + w / 2, boden - 82 - w);
        zeichneWuestenritter(g, mitte, boden - 58, nachRechts);
    }

    /** Der Ritter mit Goldmaske, der den Wurm lenkt. Er sitzt, "unten" ist der Sattel. */
    private static void zeichneWuestenritter(GraphicsContext g, double mitte, double unten, boolean nachRechts) {
        Grafik.beginne(g, mitte - 25, unten - 84, 50, nachRechts);
        // Umhang, Sattel und Beine
        Grafik.zeichneFlaeche(g, Color.web("#6e1423"), 14, 26, 32, 26, 28, 70, 14, 78, 2, 90, -8, 78, -14, 86, -10, 56);
        Grafik.zeichneFlaeche(g, Color.web("#4a2a18"), 2, 76, 48, 76, 52, 90, -2, 90);
        Grafik.zeichneLinie(g, Color.web("#3a3442"), 11, 22, 66, 38, 72, 36, 92);
        Grafik.zeichneLinie(g, GOLD, 3, 32, 76, 41, 74);
        // Rüstung
        Grafik.zeichneFlaeche(g, Color.web("#4a4356"), 10, 30, 38, 30, 36, 52, 32, 68, 14, 68, 11, 52);
        Grafik.zeichneFlaeche(g, GOLD, 14, 34, 34, 34, 30, 46, 24, 52, 18, 46);
        Grafik.zeichneFlaeche(g, Color.web("#4a4356"), 18, 37, 30, 37, 24, 47);
        g.setFill(Color.web("#29c7ff"));
        g.fillOval(21, 38, 6, 6);
        g.setFill(GOLD);
        g.fillRect(13, 62, 21, 4);
        Grafik.zeichneFlaeche(g, Color.web("#5c546b"), 0, 38, 4, 24, 18, 28, 14, 40);
        Grafik.zeichneFlaeche(g, Color.web("#5c546b"), 32, 28, 46, 24, 50, 38, 36, 40);
        Grafik.zeichneFlaeche(g, GOLD, 4, 24, -4, 12, 12, 25);
        Grafik.zeichneFlaeche(g, GOLD, 46, 24, 54, 12, 38, 25);
        // Kopf: goldene Maske mit Kopftuch und glühenden Augen
        Grafik.zeichneFlaeche(g, Color.web("#274b9c"), 12, 4, 25, -6, 38, 4, 42, 32, 34, 28, 16, 28, 8, 32);
        for (int i = 0; i < 3; i++) {
            Grafik.zeichneLinie(g, GOLD, 2, 11 - i, 12 + i * 7, 15, 11 + i * 7);
            Grafik.zeichneLinie(g, GOLD, 2, 39 + i, 12 + i * 7, 35, 11 + i * 7);
        }
        Grafik.zeichneFlaeche(g, GOLD, 16, 4, 35, 4, 36, 18, 30, 28, 22, 28, 15, 18);
        Grafik.zeichneFlaeche(g, DUNKEL, 19, 12, 25, 14, 24, 17, 19, 16);
        Grafik.zeichneFlaeche(g, DUNKEL, 28, 14, 34, 12, 34, 16, 28, 17);
        g.setFill(Color.web("#ff3b2f"));
        g.fillOval(21, 13, 3, 3);
        g.fillOval(29.5, 13, 3, 3);
        Grafik.zeichneLinie(g, DUNKEL, 1.5, 23, 23, 30, 23);
        // Lanze in der Hand
        Grafik.zeichneLinie(g, Color.web("#5a3a24"), 4, 34, 62, 66, -14);
        Grafik.zeichneFlaeche(g, Color.web("#ff4a3a"), 61, -10, 72, -34, 71, -7);
        Grafik.zeichneLinie(g, Color.web("#4a4356"), 9, 41, 34, 48, 46, 45, 38);
        g.setFill(GOLD);
        g.fillOval(41, 33, 10, 10);
        g.restore();
    }

    /** Der Wolfsmann, 62 x 96 Pixel: halb Mensch, halb Wolf. */
    public static void zeichneWolfsmann(GraphicsContext g, double x, double y, boolean nachRechts, double zeit, boolean aufBoden) {
        Grafik.beginne(g, x, y, 62, nachRechts);
        double s = aufBoden ? Math.sin(zeit * 11) * 9 : 10;
        Color fell = Color.web("#5a5560");
        Color fellHell = Color.web("#8a8490");
        Color fellDunkel = Color.web("#37333d");
        // Schwanz, hinterer Arm und hinteres Bein
        Grafik.zeichneFlaeche(g, fellDunkel, 14, 56, -4, 48, -20, 56 + s / 2, -14, 64, 2, 62, 14, 66);
        Grafik.zeichneLinie(g, fellDunkel, 10, 20, 32, 8, 46, 16 - s, 58);
        zeichneKrallen(g, 16 - s, 60);
        zeichneWolfsbein(g, 22, -s, fellDunkel);
        zeichneWolfsbein(g, 36, s, fell);
        // Breiter Körper, zerrissene Hose, Pentagramm auf der Brust
        Grafik.zeichneFlaeche(g, fell, 10, 28, 24, 20, 48, 24, 54, 36, 44, 60, 18, 62);
        Grafik.zeichneFlaeche(g, fellHell, 28, 30, 48, 30, 46, 46, 38, 58, 28, 56);
        for (int i = 0; i < 4; i++) {
            Grafik.zeichneFlaeche(g, fellDunkel, 10 + i * 3, 30 + i * 7, 3 + i * 3, 36 + i * 8, 13 + i * 3, 38 + i * 7);
        }
        Grafik.zeichneFlaeche(g, Color.web("#3d2f55"), 16, 56, 46, 55, 48, 72, 40, 67, 35, 74, 28, 67, 22, 75, 15, 70);
        Color rot = Color.web("#ff2a2a");
        double[] stern = new double[12];
        for (int i = 0; i < 6; i++) {
            double w = Math.toRadians(-90 + i * 144);
            stern[i * 2] = 38 + Math.cos(w) * 8;
            stern[i * 2 + 1] = 40 + Math.sin(w) * 8;
        }
        Grafik.zeichneLinie(g, rot, 1.3, stern);
        g.setStroke(rot);
        g.setLineWidth(1.3);
        g.strokeOval(29, 31, 18, 18);
        // Wolfskopf mit Mähne, Ohren und offenem Maul
        Grafik.zeichneFlaeche(g, fellDunkel, 16, 26, 14, 8, 24, 0, 40, 2, 50, 20, 40, 32, 24, 34);
        Grafik.zeichneFlaeche(g, fell, 22, 6, 20, -13, 33, 1);
        Grafik.zeichneFlaeche(g, fell, 34, 2, 38, -14, 46, 5);
        Grafik.zeichneFlaeche(g, Color.web("#c98a92"), 24, 1, 22.5, -7, 30, 1);
        Grafik.zeichneFlaeche(g, fell, 22, 4, 44, 2, 54, 10, 71, 14, 71, 20, 50, 23, 28, 26);
        Grafik.zeichneFlaeche(g, BLUT, 46, 21, 68, 20, 60, 28, 46, 29);
        Grafik.zeichneFlaeche(g, fellDunkel, 36, 25, 48, 28, 62, 28, 58, 34, 38, 33);
        for (int i = 0; i < 5; i++) {
            Grafik.zeichneFlaeche(g, Color.WHITE, 48 + i * 4.4, 20, 52 + i * 4.4, 20, 50 + i * 4.4, 26);
        }
        g.setFill(DUNKEL);
        g.fillOval(66, 11, 7, 6);
        g.setFill(rot);
        g.fillOval(43, 9, 7, 5);
        Grafik.zeichneLinie(g, DUNKEL, 2, 40, 6, 51, 10);
        // Vorderer Arm holt aus
        Grafik.zeichneLinie(g, fell.darker(), 13, 46, 32, 60, 42, 66, 30 + s / 2);
        Grafik.zeichneLinie(g, fell, 11, 46, 32, 60, 42, 66, 30 + s / 2);
        zeichneKrallen(g, 68, 26 + s / 2);
        g.restore();
    }

    private static void zeichneWolfsbein(GraphicsContext g, double huefte, double s, Color fell) {
        Grafik.zeichneLinie(g, fell, 12, huefte, 62, huefte + 6 + s / 2, 74);
        Grafik.zeichneLinie(g, fell, 8, huefte + 6 + s / 2, 74, huefte - 4 + s, 84, huefte + s, 93);
        Grafik.zeichneFlaeche(g, fell, huefte - 5 + s, 90, huefte + 9 + s, 90, huefte + 15 + s, 96, huefte - 6 + s, 96);
        for (int i = 0; i < 3; i++) {
            Grafik.zeichneLinie(g, KNOCHEN, 2, huefte + 5 + i * 4 + s, 94, huefte + 8 + i * 4 + s, 96);
        }
    }

    private static void zeichneKrallen(GraphicsContext g, double x, double y) {
        for (int i = -1; i <= 2; i++) {
            Grafik.zeichneLinie(g, KNOCHEN, 2.4, x + i * 3, y, x + 5 + i * 4, y + 8 - i * 2);
        }
    }

    /** Gundi, der weiße Wolf. Seine Rippen und sein Knochenbein sind blutig zu sehen. Ca. 90 x 56 Pixel. */
    public static void zeichneGundi(GraphicsContext g, double mitte, double unten, boolean nachRechts, double schritt, boolean spuckt) {
        Grafik.beginne(g, mitte - 45, unten - 56, 90, nachRechts);
        Color fell = Color.web("#f4f6fa");
        Color schatten = Color.web("#b9c1d0");
        double s = schritt * 9;
        // Buschiger Schwanz und die hinteren Beine
        Grafik.zeichneFlaeche(g, schatten, 14, 22, -2, 10, -18, 14 + schritt * 4, -12, 26, 2, 30, 14, 32);
        Grafik.zeichneFlaeche(g, fell, 12, 22, -2, 13, -13, 16 + schritt * 4, -4, 23, 10, 29);
        Grafik.zeichneLinie(g, schatten, 8, 20, 32, 14 - s, 44, 18 - s, 54);
        Grafik.zeichneLinie(g, schatten, 7, 58, 34, 62 - s, 45, 59 - s, 54);
        // Körper mit struppigem Fell
        Grafik.zeichneFlaeche(g, fell, 8, 22, 18, 15, 40, 18, 60, 13, 72, 20, 70, 36, 58, 42, 40, 38, 24, 42, 10, 36);
        Grafik.zeichneFlaeche(g, schatten, 24, 42, 40, 38, 58, 42, 52, 36, 38, 34, 26, 36);
        // Offene Seite: Blut, darin die Rippen
        Grafik.zeichneFlaeche(g, Color.web("#7a0c16"), 25, 21, 35, 18, 52, 20, 55, 29, 47, 37, 30, 37, 23, 30);
        Grafik.zeichneFlaeche(g, BLUT, 28, 23, 40, 20, 50, 23, 51, 30, 44, 34, 31, 34);
        for (int i = 0; i < 5; i++) {
            Grafik.zeichneLinie(g, KNOCHEN, 2.4, 29 + i * 5, 21, 27 + i * 5.5, 28, 31 + i * 4.6, 35);
        }
        Grafik.zeichneLinie(g, KNOCHEN, 2.6, 27, 21.5, 52, 21);
        for (int i = 0; i < 3; i++) {
            Grafik.zeichneLinie(g, BLUT, 2, 30 + i * 9, 36, 30 + i * 9, 41 + i % 2 * 5);
        }
        // Vordere Beine, eines ist unten nur noch Knochen
        Grafik.zeichneLinie(g, fell, 9, 16, 30, 22 + s, 43);
        Grafik.zeichneLinie(g, fell, 7, 22 + s, 43, 16 + s, 54);
        Grafik.zeichneLinie(g, fell, 9, 64, 30, 62 + s, 42);
        Grafik.zeichneLinie(g, BLUT, 6, 62 + s, 41, 62 + s, 45);
        Grafik.zeichneLinie(g, KNOCHEN, 3.6, 62 + s, 44, 65 + s, 54);
        g.setFill(KNOCHEN);
        g.fillOval(61 + s, 51, 11, 5);
        g.setFill(fell);
        g.fillOval(13 + s, 50, 12, 6);
        // Hals und Kopf
        Grafik.zeichneFlaeche(g, fell, 56, 18, 64, 4, 78, 2, 80, 20, 70, 34, 60, 32);
        Grafik.zeichneFlaeche(g, schatten, 66, 5, 62, -10, 73, 1);
        Grafik.zeichneFlaeche(g, fell, 72, 3, 74, -11, 81, 3);
        Grafik.zeichneFlaeche(g, fell, 66, 2, 82, 0, 90, 7, 101, 10, 101, 15, 86, 19, 70, 18);
        double maul = spuckt ? 6 : 1;
        Grafik.zeichneFlaeche(g, BLUT, 84, 17, 98, 15, 94, 17 + maul, 84, 19 + maul);
        Grafik.zeichneFlaeche(g, schatten, 74, 18, 86, 18 + maul, 96, 16 + maul, 92, 21 + maul, 76, 24);
        for (int i = 0; i < 3; i++) {
            Grafik.zeichneFlaeche(g, Color.WHITE, 87 + i * 4, 15.5, 90 + i * 4, 15, 88.5 + i * 4, 20);
        }
        g.setFill(DUNKEL);
        g.fillOval(97, 8, 6, 5);
        g.setFill(Color.web("#35d0ff"));
        g.fillOval(83, 6, 5, 4);
        Grafik.zeichneLinie(g, BLUT, 1.6, 78, 6, 82, 13);
        g.restore();
    }

    /** Die grüne Säure von Gundi, 26 x 20 Pixel. */
    public static void zeichneSaeure(GraphicsContext g, double x, double y, boolean nachRechts) {
        Grafik.beginne(g, x, y, 26, nachRechts);
        g.setFill(Color.web("#b6ff3d", 0.35));
        g.fillOval(-6, -5, 36, 30);
        g.setFill(Color.web("#6fd01f"));
        Grafik.zeichneFlaeche(g, Color.web("#6fd01f"), 16, 1, -14, 6, 2, 10, -8, 15, 16, 19);
        g.fillOval(6, 0, 20, 20);
        g.setFill(Color.web("#e4ff9c"));
        g.fillOval(13, 4, 8, 7);
        g.restore();
    }

    /** Eine Kugel aus Sand, 24 x 20 Pixel. */
    public static void zeichneSandkugel(GraphicsContext g, double x, double y) {
        g.setFill(Color.web("#ffe0a0", 0.4));
        g.fillOval(x - 5, y - 6, 34, 32);
        g.setFill(Color.web("#8a5a2a"));
        g.fillOval(x + 1, y - 1, 22, 22);
        g.setFill(Color.web("#d9a55e"));
        g.fillOval(x + 3, y, 16, 15);
        g.setFill(Color.web("#fff0c8"));
        g.fillOval(x + 6, y + 3, 5, 4);
    }

    /** Eine brennende Lanze, x und y sind die Mitte. */
    public static void zeichneLanze(GraphicsContext g, double x, double y, double winkel) {
        g.save();
        g.translate(x, y);
        g.rotate(winkel);
        Grafik.zeichneLinie(g, Color.web("#ff5a2a", 0.35), 12, -34, 0, 18, 0);
        Grafik.zeichneLinie(g, Color.web("#5a3a24"), 4, -30, 0, 14, 0);
        Grafik.zeichneFlaeche(g, Color.web("#ff4a3a"), 10, -7, 32, 0, 10, 7);
        Grafik.zeichneFlaeche(g, Color.web("#ffd0a0"), 12, -3, 28, 0, 12, 1);
        g.restore();
    }

    /** Ein Alien-Pharao im Publikum: großer grüner Kopf, schwarze Augen und goldenes Kopftuch. */
    public static void zeichneAlienPharao(GraphicsContext g, double x, double y, int nr, double zeit) {
        double huepfen = Math.abs(Math.sin(zeit * 3 + nr * 1.9)) * 6;
        g.save();
        g.translate(x, y - huepfen);
        Color haut = Color.web(nr % 2 == 0 ? "#8fd6a0" : "#a6b8d9");
        if (nr % 3 == 0) {
            // Manche heben die langen Arme
            Grafik.zeichneLinie(g, haut, 3, 5, 30, -6, 16, -4, 2);
            Grafik.zeichneLinie(g, haut, 3, 29, 30, 40, 16, 38, 2);
        }
        Grafik.zeichneFlaeche(g, haut.darker(), 7, 26, 27, 26, 32, 48, 2, 48);
        Grafik.zeichneFlaeche(g, GOLD, 5, 27, 29, 27, 25, 35, 9, 35);
        // Kopftuch in Streifen, Kopf und Kobra auf der Stirn
        Grafik.zeichneFlaeche(g, GOLD, 5, 4, 17, -6, 29, 4, 35, 28, 25, 26, 9, 26, -1, 28);
        for (int i = 0; i < 3; i++) {
            Grafik.zeichneLinie(g, Color.web("#274b9c"), 2.4, 3 - i, 9 + i * 6, 8, 8 + i * 6);
            Grafik.zeichneLinie(g, Color.web("#274b9c"), 2.4, 31 + i, 9 + i * 6, 26, 8 + i * 6);
        }
        Grafik.zeichneFlaeche(g, haut, 7, 5, 27, 5, 28, 14, 20, 27, 14, 27, 6, 14);
        g.setFill(DUNKEL);
        g.save();
        g.translate(12, 14);
        g.rotate(25);
        g.fillOval(-4, -3, 8, 6);
        g.restore();
        g.save();
        g.translate(22, 14);
        g.rotate(-25);
        g.fillOval(-4, -3, 8, 6);
        g.restore();
        g.setFill(Color.web("#7dffd6"));
        g.fillOval(10, 12, 2, 2);
        g.fillOval(20, 12, 2, 2);
        Grafik.zeichneLinie(g, haut.darker(), 1.2, 15, 23, 19, 23);
        Grafik.zeichneLinie(g, Color.web("#2bb3a3"), 2.4, 17, 4, 17, -4, 20, -8);
        g.restore();
    }
}
