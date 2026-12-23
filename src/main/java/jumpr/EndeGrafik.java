package jumpr;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.ArcType;

/** Zeichnet das Ende: den Himmel, die Figur als Gott, das Schlafzimmer und das Kind. */
public class EndeGrafik {

    private static final Color GOLD = Color.web("#ffd36b");
    private static final Color HOLZ = Color.web("#6b4128");

    /** Sterne und goldene Strahlen, die sich langsam drehen. */
    public static void zeichneHimmel(GraphicsContext g, double zeit, double staerke) {
        for (int i = 0; i < 110; i++) {
            g.setFill(Color.web("#ffffff", 0.4 + 0.4 * Math.sin(zeit * 2 + i)));
            g.fillOval(i * 173 % Main.BREITE, i * 101 % Main.HOEHE, 1 + i % 3, 1 + i % 3);
        }
        for (int i = 0; i < 18; i++) {
            double w = Math.toRadians(i * 20 + zeit * 8);
            double w2 = w + Math.toRadians(8);
            Grafik.zeichneFlaeche(g, Color.web("#ffd36b", 0.2 * staerke), 480, 300, 480 + Math.cos(w) * 760, 300 + Math.sin(w) * 760,
                    480 + Math.cos(w2) * 760, 300 + Math.sin(w2) * 760);
        }
        for (int i = 0; i < 5; i++) {
            double r = 80 + (zeit * 90 + i * 110) % 550;
            g.setStroke(Color.web("#fff3c4", 0.5 * staerke * (1 - r / 640)));
            g.setLineWidth(4);
            g.strokeOval(480 - r, 300 - r, r * 2, r * 2);
        }
    }

    /** "gott" geht von 0 (noch Mensch) bis 1 (ganz Gott). */
    public static void zeichneGott(GraphicsContext g, double mitte, double unten, int figur, double zeit, double gott) {
        g.setFill(Color.web("#fff0b8", 0.35));
        g.fillOval(mitte - 170, unten - 290, 340, 340);
        g.save();
        g.translate(mitte, unten + 60);
        g.scale(1.5 * gott, 1.5 * gott);
        EngelGrafik.zeichneFluegel(g, zeit);
        g.restore();
        if (gott < 1) {
            FigurenGrafik.zeichneSpieler(g, mitte, unten, 3, true, figur, 10 + zeit, Waffe.KEINE, Pose.STEHT);
        }
        g.save();
        g.setGlobalAlpha(gott);
        g.translate(mitte, unten);
        g.scale(3.4, 2.5);
        double w = Math.sin(zeit * 2) * 2;
        // Langes weißes Gewand mit goldenem Rand
        Grafik.zeichneFlaeche(g, Color.web("#fdfaf0"), -8, -35, 8, -35, 9, -20, 15 + w, 3, 6 + w, 0, w, 4, -7 + w, 0, -15 + w, 4, -9, -20);
        Grafik.zeichneFlaeche(g, Color.web("#d9d2c0"), -8, -35, -3, -35, -4, -18, -8 + w, 1, -15 + w, 4, -9, -20);
        Grafik.zeichneFlaeche(g, GOLD, 4, -35, 8, -35, 0, -20, -8, -14, -9, -19, -3, -23);
        Grafik.zeichneLinie(g, GOLD, 1.6, -9, -20, 9, -20);
        Grafik.zeichneLinie(g, GOLD, 1.4, 15 + w, 2, 6 + w, -1, w, 3, -7 + w, -1, -15 + w, 3);
        // Ausgebreitete Arme mit Licht in den Händen
        for (int seite = -1; seite <= 1; seite += 2) {
            Grafik.zeichneLinie(g, Color.web("#fdfaf0"), 6, seite * 7, -32, seite * 15, -28, seite * 21, -34);
            g.setFill(Color.web("#fff3a0", 0.6));
            g.fillOval(seite * 25 - 7, -46, 14, 14);
            g.setFill(Color.WHITE);
            g.fillOval(seite * 25 - 3, -42, 6, 6);
        }
        g.restore();
        if (gott >= 1) {
            FigurenGrafik.zeichneNurKopf(g, mitte, unten, 3, figur);
        }
        g.save();
        g.setGlobalAlpha(gott);
        g.translate(mitte, unten);
        g.scale(3, 3);
        // Krone und Heiligenschein über dem Kopf
        g.setStroke(GOLD);
        g.setLineWidth(2);
        g.strokeOval(-12, -74, 24, 7);
        for (int i = -3; i <= 3; i++) {
            Grafik.zeichneFlaeche(g, GOLD, i * 4 - 1.5, -74, i * 5.5, -84 + Math.abs(i) * 2, i * 4 + 1.5, -74);
        }
        g.restore();
    }

    /** Das Schlafzimmer am Morgen. "rot" von 0 bis 1 macht das Licht böse. */
    public static void zeichneZimmer(GraphicsContext g, int figur, double rot, boolean tuerOffen, double zeit) {
        Color wand = Color.web("#b9cbe0").interpolate(Color.web("#3a0d14"), rot);
        g.setFill(wand);
        g.fillRect(0, 0, Main.BREITE, Main.HOEHE);
        g.setFill(wand.deriveColor(0, 1, 0.94, 1));
        for (int i = 0; i < 12; i++) {
            g.fillRect(i * 80, 0, 38, 420);
        }
        g.setFill(Color.web("#8a5a38").interpolate(Color.web("#2a0a0c"), rot));
        g.fillRect(0, 420, Main.BREITE, 120);
        g.setFill(Color.web("#6e4428").interpolate(Color.web("#1a0608"), rot));
        for (int i = 0; i < 4; i++) {
            g.fillRect(0, 446 + i * 28, Main.BREITE, 3);
        }
        zeichneFenster(g, rot);
        zeichneTuer(g, tuerOffen);
        // Nachttisch mit Lampe und Bild vom Weltenbaum
        g.setFill(HOLZ);
        g.fillRoundRect(28, 352, 74, 84, 6, 6);
        g.setFill(HOLZ.brighter());
        g.fillRoundRect(36, 366, 58, 24, 4, 4);
        Grafik.zeichneLinie(g, GOLD, 5, 65, 350, 65, 322);
        Grafik.zeichneFlaeche(g, Color.web("#ffe9b0"), 42, 324, 52, 290, 78, 290, 88, 324);
        zeichneBett(g, figur);
    }

    private static void zeichneFenster(GraphicsContext g, double rot) {
        g.setFill(Color.web("#fdfaf5"));
        g.fillRect(420, 70, 190, 170);
        g.setFill(Color.web("#ffd9a0").interpolate(Color.web("#a80d10"), rot));
        g.fillRect(430, 80, 170, 150);
        g.setFill(Color.web("#fff3c4").interpolate(Color.web("#ff3a1a"), rot));
        g.fillOval(480, 140, 70, 70);
        g.setFill(Color.web("#8fbf7a").interpolate(Color.web("#1a0508"), rot));
        g.fillOval(405, 200, 130, 60);
        g.fillOval(510, 206, 130, 60);
        g.setFill(Color.web("#b9cbe0").interpolate(Color.web("#3a0d14"), rot));
        g.fillRect(400, 240, 240, 24);
        g.fillRect(396, 190, 24, 70);
        g.fillRect(610, 190, 34, 70);
        g.setFill(Color.web("#fdfaf5"));
        g.fillRect(511, 80, 8, 150);
        g.fillRect(430, 150, 170, 7);
        g.fillRect(412, 232, 206, 12);
        // Vorhänge
        Color stoff = Color.web("#c96a7a");
        Grafik.zeichneFlaeche(g, stoff, 402, 58, 452, 58, 436, 150, 446, 246, 400, 246);
        Grafik.zeichneFlaeche(g, stoff, 628, 58, 578, 58, 594, 150, 584, 246, 630, 246);
        Grafik.zeichneLinie(g, HOLZ, 7, 390, 57, 640, 57);
    }

    private static void zeichneTuer(GraphicsContext g, boolean offen) {
        g.setFill(HOLZ.darker());
        g.fillRect(796, 170, 122, 252);
        if (offen) {
            g.setFill(Color.web("#0d0a14"));
            g.fillRect(806, 180, 102, 242);
            Grafik.zeichneFlaeche(g, HOLZ, 908, 180, 944, 164, 944, 446, 908, 422);
            return;
        }
        g.setFill(HOLZ.brighter());
        g.fillRect(806, 180, 102, 242);
        g.setFill(HOLZ);
        g.fillRect(820, 196, 74, 88);
        g.fillRect(820, 304, 74, 100);
        g.setFill(GOLD);
        g.fillOval(812, 296, 12, 12);
    }

    /** Beide sitzen im Bett, die Decke verdeckt ihre Beine. */
    private static void zeichneBett(GraphicsContext g, int figur) {
        g.setFill(HOLZ.darker());
        g.fillRoundRect(118, 232, 330, 200, 26, 26);
        g.setFill(HOLZ);
        g.fillRoundRect(130, 244, 306, 180, 20, 20);
        g.setFill(Color.web("#fdfaf5"));
        g.fillRoundRect(146, 306, 132, 62, 30, 30);
        g.fillRoundRect(288, 306, 132, 62, 30, 30);
        int partner = figur == FigurenGrafik.FRAU ? FigurenGrafik.BLOND : FigurenGrafik.FRAU;
        FigurenGrafik.zeichneStehend(g, 212, 440, 2.7, figur);
        Grafik.beginne(g, 0, 0, 710, false);
        FigurenGrafik.zeichneStehend(g, 356, 436, 2.6, partner);
        g.restore();
        // Matratze und Decke mit Muster
        g.setFill(Color.web("#e9e2d6"));
        g.fillRoundRect(112, 392, 344, 92, 18, 18);
        g.setFill(Color.web("#4a6fa5"));
        g.fillRoundRect(106, 378, 356, 100, 30, 30);
        g.setFill(Color.web("#fdfaf5"));
        g.fillRoundRect(106, 372, 356, 24, 20, 20);
        for (int i = 0; i < 8; i++) {
            Grafik.zeichneFlaeche(g, Color.web("#6f92c4"), 130 + i * 42, 420, 142 + i * 42, 408, 154 + i * 42, 420, 142 + i * 42, 432);
        }
        g.setFill(HOLZ.darker());
        g.fillRect(118, 474, 18, 26);
        g.fillRect(432, 474, 18, 26);
    }

    /** Der Sohn im Schlafanzug. Wird "rot" größer, glühen die Augen und die Flügel wachsen. */
    public static void zeichneKind(GraphicsContext g, double mitte, double unten, double schritt, double rot, double zeit) {
        g.save();
        g.translate(mitte, unten);
        g.scale(-2.5, 2.5);
        double schlag = Math.sin(zeit * 4) * 5;
        if (rot > 0) {
            g.setFill(Color.web("#ff1a1a", 0.22 * rot));
            g.fillOval(-60, -80, 120, 110);
            zeichneTeufelsfluegel(g, -1, rot, schlag);
            zeichneTeufelsfluegel(g, 1, rot, schlag);
        }
        Color anzug = Color.web("#7fb3e0").interpolate(Color.web("#3a1a2a"), rot * 0.6);
        Color haut = Color.web("#e8b98f");
        // Beine, Körper und Arme
        Grafik.zeichneLinie(g, anzug.darker(), 5, -2.5, -13, -3 - schritt * 3, -2);
        Grafik.zeichneLinie(g, anzug, 5, 2.5, -13, 3 + schritt * 3, -2);
        g.setFill(haut);
        g.fillOval(-6 - schritt * 3, -2.5, 7, 3.5);
        g.fillOval(1 + schritt * 3, -2.5, 7, 3.5);
        Grafik.zeichneFlaeche(g, anzug, -6, -27, 6, -27, 7, -12, -7, -12);
        for (int i = 0; i < 3; i++) {
            Grafik.zeichneLinie(g, Color.web("#fdfaf5", 0.7), 1, -6, -24 + i * 4, 6, -24 + i * 4);
        }
        Grafik.zeichneLinie(g, anzug.darker(), 3.6, -6, -25, -9 - schritt * 2, -16);
        Grafik.zeichneLinie(g, anzug, 3.6, 6, -25, 9 + schritt * 2, -16);
        g.setFill(haut);
        g.fillOval(-11.5 - schritt * 2, -17, 4.5, 4.5);
        g.fillOval(7 + schritt * 2, -17, 4.5, 4.5);
        // Großer Kopf mit Haaren
        g.fillOval(-9, -45, 19, 19);
        g.setFill(Color.web("#4a2d1d"));
        g.fillArc(-10, -47, 21, 19, 10, 190, ArcType.CHORD);
        Grafik.zeichneFlaeche(g, Color.web("#4a2d1d"), -10, -40, -4, -44, -7, -33);
        Grafik.zeichneFlaeche(g, Color.web("#4a2d1d"), -2, -44, 9, -43, 4, -38, 1, -41, -1, -37);
        zeichneKinderaugen(g, rot);
        if (rot > 0.4) {
            // Kleine Hörner und ein böses Lächeln
            Grafik.zeichneFlaeche(g, Color.web("#7a0d14"), -7, -45, -10, -53 * rot, -3, -46);
            Grafik.zeichneFlaeche(g, Color.web("#7a0d14"), 4, -46, 9, -53 * rot, 8, -44);
            g.setFill(Color.web("#3a0508"));
            g.fillArc(-2, -34, 9, 6, 180, 180, ArcType.CHORD);
        } else {
            Grafik.zeichneLinie(g, Color.web("#a8604a"), 1, 1, -30.5, 5, -30.5);
        }
        g.restore();
    }

    private static void zeichneKinderaugen(GraphicsContext g, double rot) {
        for (int i = 0; i < 2; i++) {
            double x = -1.5 + i * 6;
            g.setFill(Color.web("#ff1a1a", 0.45 * rot));
            g.fillOval(x - 2.5, -40, 8.5, 8.5);
            g.setFill(Color.WHITE.interpolate(Color.web("#ff2a1a"), rot));
            g.fillOval(x, -38, 4, 4.2);
            g.setFill(Color.web("#3a2416").interpolate(Color.web("#ffd0a0"), rot));
            g.fillOval(x + 1.4, -37.2, 1.9, 2.6);
        }
    }

    private static void zeichneTeufelsfluegel(GraphicsContext g, int seite, double groesse, double schlag) {
        double s = seite * groesse;
        double h = groesse;
        Color rot = Color.web("#c4141c");
        Grafik.zeichneFlaeche(g, rot, s * 4, -22, s * 22, -52 * h - schlag, s * 52, -58 * h - schlag, s * 46, -40 * h - schlag,
                s * 58, -28 * h, s * 42, -24 * h, s * 44, -10 * h, s * 26, -14 * h, s * 16, -6 * h, s * 4, -14);
        Grafik.zeichneLinie(g, rot.darker().darker(), 2, s * 4, -22, s * 22, -52 * h - schlag, s * 52, -58 * h - schlag);
        Grafik.zeichneLinie(g, rot.darker().darker(), 1.4, s * 22, -50 * h - schlag, s * 57, -28 * h);
        Grafik.zeichneLinie(g, rot.darker().darker(), 1.4, s * 22, -50 * h - schlag, s * 43, -11 * h);
        Grafik.zeichneLinie(g, rot.darker().darker(), 1.4, s * 22, -50 * h - schlag, s * 17, -7 * h);
    }
}
